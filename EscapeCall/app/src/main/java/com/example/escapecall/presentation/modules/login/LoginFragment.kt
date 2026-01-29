package com.example.escapecall.presentation.modules.login

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.escapecall.R
import com.example.escapecall.databinding.FragmentLoginBinding
import com.example.escapecall.presentation.modules.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint

/**
 * LoginFragment is responsible for handling the login screen UI and interactions.
 * It validates user credentials and navigates to the MainActivity upon successful login.
 */
@AndroidEntryPoint
class LoginFragment : Fragment() {

    private val loginViewModel: LoginViewModel by viewModels()
    private lateinit var binding: FragmentLoginBinding

    /**
     * Called to have the fragment instantiate its user interface view.
     *
     * @param inflater The LayoutInflater object that can be used to inflate any views in the fragment.
     * @param container If non-null, this is the parent view that the fragment's UI should be attached to.
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     * @return Return the View for the fragment's UI, or null.
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Called immediately after onCreateView has returned, but before any saved state has been restored in to the view.
     *
     * @param view The View returned by onCreateView.
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        with(binding) {
            btnLogin.setOnClickListener {
                loginViewModel.clickedOnLogin(
                    etEmail.text.toString(),
                    etPassword.text.toString()
                )
            }
        }

        loginViewModel.isCorrect.observe(viewLifecycleOwner) { dataCorrect ->
            if (dataCorrect) {
                Toast.makeText(requireContext(), getString(R.string.login_correct), Toast.LENGTH_SHORT).show()
                startActivity(Intent(context, MainActivity::class.java))
                activity?.finish()
            } else {
                Toast.makeText(requireContext(), getString(R.string.login_incorrect), Toast.LENGTH_SHORT).show()
            }
        }
    }
}
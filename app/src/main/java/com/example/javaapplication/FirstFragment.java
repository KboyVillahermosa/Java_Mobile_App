package com.example.javaapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.javaapplication.databinding.FragmentFirstBinding; // Make sure this corresponds to your login form XML name

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding; // This type is generated from your layout file name (e.g., fragment_first.xml -> FragmentFirstBinding)

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        // Ensure FragmentFirstBinding.inflate matches the XML file name for your login form
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Use the ID of the button from your LOGIN FORM XML (e.g., login_button)
        binding.loginButton.setOnClickListener(v -> {
            // Example: Get text from username field (assuming its ID is username_edit_text in the XML)
            // String username = binding.usernameEditText.getText().toString();
            // Example: Get text from password field (assuming its ID is password_edit_text in the XML)
            // String password = binding.passwordEditText.getText().toString();

            // Perform login logic here...

            // Then navigate if login is successful
            NavHostFragment.findNavController(FirstFragment.this)
                    .navigate(R.id.action_FirstFragment_to_SecondFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Good practice to avoid memory leaks
    }
}
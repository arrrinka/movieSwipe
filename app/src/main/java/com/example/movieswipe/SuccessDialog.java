package com.example.movieswipe;

import android.app.Activity;
import android.app.Dialog;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

public class SuccessDialog {

    public static void show(Activity activity,
                            String title,
                            String message) {

        Dialog dialog = new Dialog(activity);

        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success);
        dialog.setCancelable(true);

        TextView successTitle = dialog.findViewById(R.id.successTitle);
        TextView successMessage = dialog.findViewById(R.id.successMessage);
        Button continueButton = dialog.findViewById(R.id.successContinueButton);

        successTitle.setText(title);
        successMessage.setText(message);

        continueButton.setOnClickListener(v -> dialog.dismiss());

        Window window = dialog.getWindow();

        if (window != null) {
            window.setBackgroundDrawableResource(
                    android.R.color.transparent);

            window.setLayout(
                    (int) (activity.getResources()
                            .getDisplayMetrics().widthPixels * 0.88),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT);

            window.addFlags(
                    android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND);

            android.view.WindowManager.LayoutParams params =
                    window.getAttributes();

            params.dimAmount = 0.65f;
            window.setAttributes(params);
        }

        dialog.show();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout(
                    (int) (activity.getResources()
                            .getDisplayMetrics().widthPixels * 0.88),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }
}

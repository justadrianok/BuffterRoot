package com.questmodding.root;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final String SINGULARITY_PACKAGE = "com.lumi.singularity";
    private static final String RELEASES_URL = "https://github.com/Lumince/singularity/releases";

    private TextView device;
    private TextView firmware;
    private TextView compatibility;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setBackgroundColor(Color.rgb(8, 10, 18));

        TextView title = new TextView(this);
        title.setText("QUEST MODDING");
        title.setTextColor(Color.rgb(45, 130, 255));
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, android.graphics.Typeface.BOLD);

        device = new TextView(this);
        device.setTextColor(Color.WHITE);
        device.setTextSize(21);
        device.setGravity(Gravity.CENTER);
        device.setPadding(0, 26, 0, 8);

        firmware = new TextView(this);
        firmware.setTextColor(Color.LTGRAY);
        firmware.setTextSize(14);
        firmware.setGravity(Gravity.CENTER);
        firmware.setPadding(0, 8, 0, 8);

        compatibility = new TextView(this);
        compatibility.setTextColor(Color.rgb(220, 230, 245));
        compatibility.setTextSize(14);
        compatibility.setGravity(Gravity.CENTER);
        compatibility.setPadding(8, 8, 8, 18);

        Button refresh = new Button(this);
        refresh.setText("Refresh headset firmware");
        refresh.setAllCaps(false);
        refresh.setOnClickListener(v -> refreshHeadsetInfo());

        Button open = new Button(this);
        open.setText("Open Singularity / Get Official APK");
        open.setAllCaps(false);
        open.setOnClickListener(v -> {
            // Re-read the headset's live Android properties immediately before handoff.
            refreshHeadsetInfo();
            openSingularity();
        });

        TextView note = new TextView(this);
        note.setText("Firmware is read directly from this headset using Android system properties. "
                + "No PC or ADB command is needed. Quest Modding does not perform root itself; "
                + "the official Singularity app handles the rooting process and its own compatibility checks.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(12);
        note.setGravity(Gravity.CENTER);
        note.setPadding(8, 20, 8, 0);

        layout.addView(title);
        layout.addView(device);
        layout.addView(firmware);
        layout.addView(compatibility);
        layout.addView(refresh);
        layout.addView(open);
        layout.addView(note);
        setContentView(layout);

        refreshHeadsetInfo();
    }

    private void refreshHeadsetInfo() {
        String deviceCode = Build.DEVICE == null ? "" : Build.DEVICE.toLowerCase(Locale.ROOT);
        String incremental = Build.VERSION.INCREMENTAL == null ? "" : Build.VERSION.INCREMENTAL;
        String display = Build.DISPLAY == null ? "" : Build.DISPLAY;
        String model = Build.MODEL == null ? "" : Build.MODEL;

        device.setText(QuestDeviceProfile.displayName()
                + (model.isEmpty() ? "" : "\nModel: " + model));
        firmware.setText("Device code: " + (deviceCode.isEmpty() ? "unknown" : deviceCode)
                + "\nFirmware build: " + (incremental.isEmpty() ? "unavailable" : incremental)
                + (display.isEmpty() ? "" : "\nBuild display: " + display));
        compatibility.setText(getCompatibilityMessage(deviceCode, incremental));
    }

    private String getCompatibilityMessage(String device, String build) {
        if (build == null || build.trim().isEmpty()) {
            return "Compatibility: firmware could not be read. Open Android settings and check for updates; do not proceed based on this screen.";
        }

        if ("hollywood".equals(device)) {
            return "Detected Quest 2 firmware. Singularity must verify this exact build before rooting.";
        } else if ("eureka".equals(device)) {
            return "Detected Quest 3 firmware. Singularity must verify this exact build before rooting.";
        } else if ("panther".equals(device)) {
            return "Detected Quest 3S firmware. Singularity must verify this exact build before rooting.";
        }
        return "Compatibility: headset model not recognized. Check Singularity's official supported-device information.";
    }

    private void openSingularity() {
        Intent launch = getPackageManager().getLaunchIntentForPackage(SINGULARITY_PACKAGE);
        if (launch != null) {
            startActivity(launch);
        } else {
            Intent browser = new Intent(Intent.ACTION_VIEW, Uri.parse(RELEASES_URL));
            startActivity(browser);
        }
    }
}

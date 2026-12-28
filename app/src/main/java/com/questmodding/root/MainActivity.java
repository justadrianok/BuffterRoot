package com.questmodding.root;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final String SINGULARITY_PACKAGE = "com.lumi.singularity";
    private static final String RELEASES_URL = "https://github.com/Lumince/singularity/releases";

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

        TextView device = new TextView(this);
        device.setText(QuestDeviceProfile.displayName());
        device.setTextColor(Color.WHITE);
        device.setTextSize(21);
        device.setGravity(Gravity.CENTER);
        device.setPadding(0, 26, 0, 8);

        String build = Build.VERSION.INCREMENTAL == null ? "" : Build.VERSION.INCREMENTAL;
        String deviceCode = Build.DEVICE == null ? "" : Build.DEVICE.toLowerCase(Locale.ROOT);
        TextView firmware = new TextView(this);
        firmware.setText("Device code: " + (deviceCode.isEmpty() ? "unknown" : deviceCode)
                + "\nFirmware: " + (build.isEmpty() ? "unknown" : build));
        firmware.setTextColor(Color.LTGRAY);
        firmware.setTextSize(14);
        firmware.setGravity(Gravity.CENTER);
        firmware.setPadding(0, 8, 0, 18);

        TextView compatibility = new TextView(this);
        compatibility.setText(getCompatibilityMessage(deviceCode, build));
        compatibility.setTextColor(Color.rgb(220, 230, 245));
        compatibility.setTextSize(14);
        compatibility.setGravity(Gravity.CENTER);
        compatibility.setPadding(8, 8, 8, 22);

        Button open = new Button(this);
        open.setText("Open Singularity / Get Official APK");
        open.setAllCaps(false);
        open.setOnClickListener(v -> openSingularity());

        TextView note = new TextView(this);
        note.setText("Root is performed by the official Singularity app, not by Quest Modding. "
                + "Compatibility depends on the exact firmware. Do not update or flash firmware "
                + "based on this preliminary check.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(12);
        note.setGravity(Gravity.CENTER);
        note.setPadding(8, 24, 8, 0);

        layout.addView(title);
        layout.addView(device);
        layout.addView(firmware);
        layout.addView(compatibility);
        layout.addView(open);
        layout.addView(note);
        setContentView(layout);
    }

    private String getCompatibilityMessage(String device, String build) {
        long number;
        try {
            String digits = build.replaceAll("[^0-9]", "");
            if (digits.isEmpty()) return "Compatibility: unable to read firmware build.";
            number = Long.parseLong(digits);
        } catch (NumberFormatException ex) {
            return "Compatibility: unable to parse firmware build.";
        }

        long ceiling;
        String name;
        if ("hollywood".equals(device)) {
            name = "Quest 2";
            ceiling = 52371960014100150L;
        } else if ("eureka".equals(device)) {
            name = "Quest 3";
            ceiling = 52433670036000520L;
        } else if ("panther".equals(device)) {
            name = "Quest 3S";
            ceiling = 3814840024700610L;
        } else {
            return "Compatibility: device code not recognized. Check the official release notes.";
        }

        if (number > ceiling) {
            return name + ": build is above Singularity's published v1.0.13 ceiling. "
                    + "Do not assume it is rootable.";
        }
        return name + ": build is at or below the published v1.0.13 ceiling. "
                + "This is not a guarantee; verify the exact build in Singularity's release notes.";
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

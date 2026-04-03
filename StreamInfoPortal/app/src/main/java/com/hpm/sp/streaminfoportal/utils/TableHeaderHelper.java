package com.hpm.sp.streaminfoportal.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.ActionBar;
import android.view.Gravity;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.hpm.sp.streaminfoportal.R;

/**
 * Helper class for creating table header rows.
 * Eliminates duplication of 5 language-specific header methods in EkadashiActivity.
 */
public class TableHeaderHelper {

    /**
     * Adds a header row with 7 columns to the given TableLayout.
     *
     * @param context the context
     * @param table   the TableLayout to add the header to
     * @param headers array of 7 header labels (maasa, paksha, dashami, ekadashi, dwadashi, darsha, vishnuPanchaka)
     */
    public static void addHeaderRow(Context context, TableLayout table, String[] headers) {
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.table_shape);
        TableRow tr = new TableRow(context);
        tr.setGravity(Gravity.CENTER);
        tr.setLayoutParams(new ActionBar.LayoutParams(
                TableRow.LayoutParams.MATCH_PARENT,
                TableRow.LayoutParams.MATCH_PARENT));

        for (String header : headers) {
            TextView tv = new TextView(context);
            tv.setText(header);
            tv.setTextSize(14);
            tv.setPadding(10, 0, 10, 0);
            tv.setSingleLine(false);
            tv.setGravity(Gravity.CENTER);
            tv.setTextColor(Color.DKGRAY);
            tv.setBackground(drawable);
            tr.addView(tv);
        }

        table.setColumnStretchable(0, true);
        table.setColumnStretchable(1, true);
        table.setColumnStretchable(2, true);
        table.addView(tr, new TableRow.LayoutParams(
                TableRow.LayoutParams.MATCH_PARENT,
                TableRow.LayoutParams.MATCH_PARENT));
    }

    public static String[] getEnglishHeaders() {
        return new String[]{"māsa", "pakṣa", "daśamī", "ekādaśī", "dvādaśī", "darśa / pūrṇimā", "viśṇu pañcaka (śravaṇā)"};
    }

    public static String[] getSanskritHeaders() {
        return new String[]{"मास", "पक्ष", "दशमी", "एकादशी", "द्वादशी", "दर्श / पूर्णिमा", "विश्णु पञ्चक (श्रवणा)"};
    }

    public static String[] getTamilHeaders() {
        return new String[]{"மாஸ", "பகஂஷ", "தஸமீ", "ஏகாதஸீ", "தஂவாதஸீ", "தரஂஸ / பூரஂணிமா", "விஸஂணு பஞஂசக (ஸஂரவணா)"};
    }

    public static String[] getKannadaHeaders() {
        return new String[]{"ಮಾಸ", "ಪಕ್ಷ", "ದಶಮೀ", "ಏಕಾದಶೀ", "ದ್ವಾದಶೀ", "ದರ್ಶ / ಪೂರ್ಣಿಮಾ", "ವಿಶ್ಣು ಪಞ್ಚಕ (ಶ್ರವಣಾ)"};
    }

    public static String[] getTeluguHeaders() {
        return new String[]{"మాస", "పక్ష", "దశమీ", "ఏకాదశీ", "ద్వాదశీ", "దర్శ / పూర్ణిమా", "విశ్ణు పఞ్చక (శ్రవణా)"};
    }

    /**
     * Returns the header labels for the given language.
     */
    public static String[] getHeadersForLanguage(String language) {
        switch (language) {
            case "Sanskrit":
                return getSanskritHeaders();
            case "Tamil":
                return getTamilHeaders();
            case "Kannada":
                return getKannadaHeaders();
            case "Telugu":
                return getTeluguHeaders();
            case "English":
            default:
                return getEnglishHeaders();
        }
    }
}

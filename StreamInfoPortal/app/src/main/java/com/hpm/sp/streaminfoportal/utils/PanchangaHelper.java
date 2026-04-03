package com.hpm.sp.streaminfoportal.utils;

import android.widget.TextView;

import com.hpm.sp.streaminfoportal.Models.PanchangaObject;

/**
 * Helper class to bind PanchangaObject data to UI TextViews.
 * Eliminates code duplication between MainActivity and EventActivity.
 */
public class PanchangaHelper {

    /**
     * Binds panchanga data fields to the corresponding TextViews.
     *
     * @param pObject           the PanchangaObject containing the data
     * @param panchangaYear     TextView for Samvatsara
     * @param panchangaAyana    TextView for Ayana
     * @param panchangaRitu     TextView for Ruthu
     * @param panchangaMonth    TextView for Maasa
     * @param panchangaPaksham  TextView for Paksha
     * @param panchangaTithi    TextView for Thithi
     * @param panchangaVaara    TextView for Vaasara
     * @param panchangaNakshatram TextView for Nakshathra
     * @param panchangaYoga     TextView for Yoga
     * @param panchangaKarana   TextView for Karana
     * @param panchangaTEndTime TextView for Thithi end time
     * @param panchangaNEndTime TextView for Nakshatra end time
     * @param panchangaShThithi TextView for Shuddha Thithi
     * @param panchangaEvents   TextView for Events
     * @param yEndTime          TextView for Yoga end time
     * @param kEndTime          TextView for Karana end time
     * @param shTEndTime        TextView for Shuddha Thithi end time
     * @param sunRiseTime       TextView for Sunrise time
     * @param maasaNiyamaka     TextView for Maasa Niyamaka
     */
    public static void bindPanchangaToViews(PanchangaObject pObject,
                                            TextView panchangaYear,
                                            TextView panchangaAyana,
                                            TextView panchangaRitu,
                                            TextView panchangaMonth,
                                            TextView panchangaPaksham,
                                            TextView panchangaTithi,
                                            TextView panchangaVaara,
                                            TextView panchangaNakshatram,
                                            TextView panchangaYoga,
                                            TextView panchangaKarana,
                                            TextView panchangaTEndTime,
                                            TextView panchangaNEndTime,
                                            TextView panchangaShThithi,
                                            TextView panchangaEvents,
                                            TextView yEndTime,
                                            TextView kEndTime,
                                            TextView shTEndTime,
                                            TextView sunRiseTime,
                                            TextView maasaNiyamaka) {
        if (pObject == null) return;

        panchangaYear.setText(pObject.getSamvatsara());
        panchangaAyana.setText(pObject.getAyana());
        panchangaRitu.setText(pObject.getRuthu());
        panchangaMonth.setText(pObject.getMaasa());
        panchangaPaksham.setText(pObject.getPaksha());
        panchangaTithi.setText(pObject.getThithi());
        panchangaVaara.setText(pObject.getVaasara());
        panchangaNakshatram.setText(pObject.getNakshathra());
        panchangaYoga.setText(pObject.getYoga());
        panchangaKarana.setText(pObject.getKarana());
        panchangaTEndTime.setText(pObject.gettEndTime());
        panchangaNEndTime.setText(pObject.getnEndTime());
        panchangaShThithi.setText(pObject.getShThithi());
        panchangaEvents.setText(pObject.getEvents());
        yEndTime.setText(pObject.getyEndTime());
        kEndTime.setText(pObject.getkEndTime());
        shTEndTime.setText(pObject.getShTEndTime());
        sunRiseTime.setText(pObject.getSunriseTime());
        maasaNiyamaka.setText(pObject.getMaasaNiyamaka());
    }
}

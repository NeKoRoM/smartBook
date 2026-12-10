package com.mbridge.msdk.p229c;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.k */
/* JADX INFO: loaded from: classes10.dex */
public final class C16184k extends C16176c {
    /* JADX INFO: renamed from: c */
    public static C16184k m111518c(String str) {
        C16184k c16184k = new C16184k();
        try {
            c16184k.m111427b(str);
            c16184k.m111456p(1);
            c16184k.m111452n(1);
            c16184k.m111454o(5);
            c16184k.m111430c(1);
            c16184k.m111432d(1);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("UnitSetting", e3.getMessage());
            }
        }
        return c16184k;
    }

    /* JADX INFO: renamed from: d */
    public static C16184k m111519d(String str) {
        C16184k c16184k = new C16184k();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(8);
        c16184k.m111456p(1);
        c16184k.m111427b(str);
        c16184k.m111424a(arrayList);
        c16184k.m111428b(arrayList2);
        c16184k.m111452n(1);
        c16184k.m111430c(-2);
        c16184k.m111432d(-2);
        c16184k.m111454o(5);
        c16184k.m111422a(3600L);
        c16184k.m111440h(2);
        c16184k.m111421a(1);
        c16184k.m111448l(100);
        c16184k.m111434e(0);
        c16184k.m111436f(1);
        c16184k.m111442i(0);
        c16184k.m111450m(60);
        c16184k.m111444j(10);
        c16184k.m111446k(60);
        return c16184k;
    }

    /* JADX INFO: renamed from: e */
    public static C16184k m111520e(String str) {
        C16184k c16184k = new C16184k();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            c16184k.m111424a(arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(30);
            c16184k.m111428b(arrayList2);
            c16184k.m111427b(str);
            c16184k.m111456p(1);
            c16184k.m111452n(1);
            c16184k.m111430c(-2);
            c16184k.m111432d(-2);
            c16184k.m111454o(5);
            c16184k.m111422a(3600L);
            c16184k.m111440h(2);
            c16184k.m111421a(3);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("UnitSetting", e3.getMessage());
            }
        }
        return c16184k;
    }

    /* JADX INFO: renamed from: f */
    public static C16184k m111521f(String str) {
        C16184k c16184kM111523y = m111523y();
        c16184kM111523y.m111421a(0);
        return c16184kM111523y;
    }

    /* JADX INFO: renamed from: g */
    public static C16184k m111522g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return C16176c.m111419a(new JSONObject(str));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("UnitSetting", "parseSetting", e3);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static C16184k m111523y() {
        return new C16184k();
    }
}

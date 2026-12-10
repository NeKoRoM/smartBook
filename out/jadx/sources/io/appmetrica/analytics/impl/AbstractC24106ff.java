package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ff */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24106ff {
    /* JADX INFO: renamed from: a */
    public static final String m145140a(C24020c9 c24020c9) {
        String string;
        StringBuilder sb = new StringBuilder("Event sent: ");
        int i3 = c24020c9.f164502c;
        String str = c24020c9.f164503d;
        byte[] bArr = c24020c9.f164504e;
        if (i3 == 1) {
            string = "Attribution";
        } else if (i3 == 2) {
            string = "Session start";
        } else if (i3 == 4) {
            if (str == null) {
                str = "null";
            }
            StringBuilder sb2 = new StringBuilder(str);
            if (bArr != null) {
                String str2 = new String(bArr, Charsets.UTF_8);
                if (!TextUtils.isEmpty(str2)) {
                    sb2.append(" with value ");
                    sb2.append(str2);
                }
            }
            string = sb2.toString();
        } else if (i3 == 5) {
            string = "Referrer";
        } else if (i3 == 7) {
            string = "Session heartbeat";
        } else if (i3 == 13) {
            string = "The very first event";
        } else if (i3 == 35) {
            string = "E-Commerce";
        } else if (i3 == 40) {
            string = "Ad revenue (ILRD)";
        } else if (i3 == 42) {
            string = "External attribution";
        } else if (i3 == 16) {
            string = "Open";
        } else if (i3 == 17) {
            string = "Update";
        } else if (i3 == 20) {
            string = "User profile update";
        } else if (i3 != 21) {
            switch (i3) {
                case 25:
                    string = "ANR";
                    break;
                case 26:
                    string = "Crash: " + str;
                    break;
                case 27:
                    string = "Error: " + str;
                    break;
                default:
                    string = "type=" + i3;
                    break;
            }
        } else {
            string = "Revenue";
        }
        sb.append(string);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final String m145141a(String str, EnumC23871Wa enumC23871Wa, String str2, String str3) {
        if (!AbstractC24442s9.f165693d.contains(EnumC23871Wa.m144697a(enumC23871Wa.f164071a))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(": ");
        sb.append(enumC23871Wa.name());
        if (AbstractC24442s9.f165695f.contains(enumC23871Wa) && !TextUtils.isEmpty(str2)) {
            sb.append(" with name ");
            sb.append(str2);
        }
        if (AbstractC24442s9.f165694e.contains(enumC23871Wa) && !TextUtils.isEmpty(str3)) {
            sb.append(" with value ");
            sb.append(str3);
        }
        return sb.toString();
    }
}

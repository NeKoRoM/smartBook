package com.p346my.target.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public class MyTargetPrivacy {
    private static boolean ageRestricted;

    @Nullable
    private static Boolean ccpaConsent;

    @Nullable
    private static Boolean consent;

    @Nullable
    private static Boolean iabConsent;

    @Nullable
    public final Boolean ccpaUserConsent;

    @Nullable
    public final Boolean iabUserConsent;
    public final boolean userAgeRestricted;

    @Nullable
    public final Boolean userConsent;

    public MyTargetPrivacy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, boolean z2) {
        this.userConsent = bool;
        this.ccpaUserConsent = bool2;
        this.iabUserConsent = bool3;
        this.userAgeRestricted = z2;
    }

    @NonNull
    public static MyTargetPrivacy currentPrivacy() {
        return new MyTargetPrivacy(consent, ccpaConsent, iabConsent, ageRestricted);
    }

    public static void setCcpaUserConsent(boolean z2) {
        ccpaConsent = Boolean.valueOf(z2);
    }

    public static void setIabUserConsent(boolean z2) {
        iabConsent = Boolean.valueOf(z2);
    }

    public static void setUserAgeRestricted(boolean z2) {
        ageRestricted = z2;
    }

    public static void setUserConsent(boolean z2) {
        consent = Boolean.valueOf(z2);
    }

    public boolean isConsent() {
        Boolean bool = Boolean.FALSE;
        return (bool.equals(this.userConsent) || bool.equals(this.ccpaUserConsent) || bool.equals(this.iabUserConsent)) ? false : true;
    }
}

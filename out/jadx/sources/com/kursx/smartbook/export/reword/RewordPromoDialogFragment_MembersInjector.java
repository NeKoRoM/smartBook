package com.kursx.smartbook.export.reword;

import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class RewordPromoDialogFragment_MembersInjector implements MembersInjector<RewordPromoDialogFragment> {
    /* JADX INFO: renamed from: a */
    public static void m102793a(RewordPromoDialogFragment rewordPromoDialogFragment, AnalyticsImpl analyticsImpl) {
        rewordPromoDialogFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m102794b(RewordPromoDialogFragment rewordPromoDialogFragment, DatabaseHelper databaseHelper) {
        rewordPromoDialogFragment.databaseHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: c */
    public static void m102795c(RewordPromoDialogFragment rewordPromoDialogFragment, Preferences preferences) {
        rewordPromoDialogFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m102796d(RewordPromoDialogFragment rewordPromoDialogFragment, PurchasesChecker purchasesChecker) {
        rewordPromoDialogFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: e */
    public static void m102797e(RewordPromoDialogFragment rewordPromoDialogFragment, RegionManagerImpl regionManagerImpl) {
        rewordPromoDialogFragment.regionManager = regionManagerImpl;
    }
}

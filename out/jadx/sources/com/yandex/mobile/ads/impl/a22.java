package com.yandex.mobile.ads.impl;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class a22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final List<String> f149696a = CollectionsKt.m151045q("The integrated version of the Yandex Mobile Ads SDK is outdated.", "Please update com.yandex.android:mobileads to the latest version.");

    /* JADX INFO: renamed from: a */
    private static String m133700a(int i3, String str) {
        return "* " + str + StringsKt.m157959F(" ", i3 - str.length()) + " *";
    }

    /* JADX INFO: renamed from: a */
    private static List m133701a() {
        if (C21413ck.m134958a() == null) {
            return CollectionsKt.m151042n();
        }
        return CollectionsKt.m151033e("Changelog: " + C21413ck.m134958a());
    }

    /* JADX INFO: renamed from: b */
    public static void m133702b() {
        Integer numValueOf;
        List listT0 = CollectionsKt.m151106T0(CollectionsKt.m151106T0(f149696a, CollectionsKt.m151045q("Learn more about the latest version of the SDK here:", "https://yandex.ru/dev/mobile-ads/doc/android/quick-start/android-ads-component.html")), m133701a());
        Iterator it = listT0.iterator();
        String strE0 = null;
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((String) it.next()).length());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((String) it.next()).length());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            String strF = StringsKt.m157959F("*", iIntValue + 4);
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listT0, 10));
            Iterator it2 = listT0.iterator();
            while (it2.hasNext()) {
                arrayList.add(m133700a(iIntValue, (String) it2.next()));
            }
            strE0 = CollectionsKt.m151091E0(CollectionsKt.m151107U0(CollectionsKt.m151106T0(CollectionsKt.m151033e(strF), arrayList), strF), "\n", null, null, 0, null, null, 62, null);
        }
        Log.e("Yandex Mobile Ads", "Yandex Mobile Ads version validation\n" + strE0 + "\n");
    }
}

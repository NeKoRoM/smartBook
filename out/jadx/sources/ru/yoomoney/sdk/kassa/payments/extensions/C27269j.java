package ru.yoomoney.sdk.kassa.payments.extensions;

import android.view.ViewGroup;
import android.widget.ViewAnimator;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.j */
/* JADX INFO: loaded from: classes12.dex */
@JvmName
public final class C27269j {
    /* JADX INFO: renamed from: a */
    public static final void m167007a(ViewAnimator viewAnimator, ViewGroup child) {
        Intrinsics.m151744j(viewAnimator, "<this>");
        Intrinsics.m151744j(child, "child");
        viewAnimator.setDisplayedChild(viewAnimator.indexOfChild(child));
    }
}

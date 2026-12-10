package com.arkivanov.decompose;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke", "()Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final class RetainedComponentKt$retainedComponent$4 extends Lambda implements Function0<Boolean> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Fragment f61152g;

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        FragmentActivity activity = this.f61152g.getActivity();
        return Boolean.valueOf(activity != null ? activity.isChangingConfigurations() : false);
    }
}

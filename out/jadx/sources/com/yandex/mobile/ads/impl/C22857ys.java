package com.yandex.mobile.ads.impl;

import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ys */
/* JADX INFO: loaded from: classes6.dex */
public final class C22857ys implements jr0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final CheckBox f161553a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ProgressBar f161554b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final TextView f161555c;

    public C22857ys() {
        this(0);
    }

    public /* synthetic */ C22857ys(int i3) {
        this(null, null, null);
    }

    public C22857ys(@Nullable CheckBox checkBox, @Nullable ProgressBar progressBar, @Nullable TextView textView) {
        this.f161553a = checkBox;
        this.f161554b = progressBar;
        this.f161555c = textView;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22857ys)) {
            return false;
        }
        C22857ys c22857ys = (C22857ys) obj;
        return Intrinsics.m151739e(this.f161553a, c22857ys.f161553a) && Intrinsics.m151739e(this.f161554b, c22857ys.f161554b) && Intrinsics.m151739e(this.f161555c, c22857ys.f161555c);
    }

    @Override // com.yandex.mobile.ads.impl.jr0
    @Nullable
    public final TextView getCountDownProgress() {
        return this.f161555c;
    }

    @Override // com.yandex.mobile.ads.impl.jr0
    @Nullable
    public final CheckBox getMuteControl() {
        return this.f161553a;
    }

    @Override // com.yandex.mobile.ads.impl.jr0
    @Nullable
    public final ProgressBar getVideoProgress() {
        return this.f161554b;
    }

    public final int hashCode() {
        CheckBox checkBox = this.f161553a;
        int iHashCode = (checkBox == null ? 0 : checkBox.hashCode()) * 31;
        ProgressBar progressBar = this.f161554b;
        int iHashCode2 = (iHashCode + (progressBar == null ? 0 : progressBar.hashCode())) * 31;
        TextView textView = this.f161555c;
        return iHashCode2 + (textView != null ? textView.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "CustomControlsContainer(muteControl=" + this.f161553a + ", videoProgress=" + this.f161554b + ", countDownProgress=" + this.f161555c + ")";
    }
}

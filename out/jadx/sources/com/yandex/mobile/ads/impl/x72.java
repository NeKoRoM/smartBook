package com.yandex.mobile.ads.impl;

import android.graphics.Matrix;
import android.view.TextureView;
import com.monetization.ads.exo.metadata.Metadata;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class x72 implements gc1.InterfaceC21664b {

    /* JADX INFO: renamed from: a */
    @Nullable
    private ls1 f160791a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private ls1 f160792b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private TextureView f160793c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private z72 f160794d;

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136652a(int i3) {
        sk2.m140755a(this, i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m142674a(@Nullable TextureView textureView) {
        this.f160793c = textureView;
        if (this.f160794d == null || textureView == null) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(0.0f, 0.0f, 0.0f, 0.0f);
        textureView.setTransform(matrix);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136653a(Metadata metadata) {
        sk2.m140756b(this, metadata);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136654a(ac1 ac1Var) {
        sk2.m140757c(this, ac1Var);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136655a(@NotNull d82 videoSize) {
        Matrix matrixM143103a;
        Intrinsics.m151744j(videoSize, "videoSize");
        int iD = videoSize.f151330b;
        float f3 = videoSize.f151333e;
        if (f3 > 0.0f) {
            iD = MathKt.m151831d(iD * f3);
        }
        ls1 ls1Var = new ls1(iD, videoSize.f151331c);
        this.f160791a = ls1Var;
        ls1 ls1Var2 = this.f160792b;
        z72 z72Var = this.f160794d;
        TextureView textureView = this.f160793c;
        if (ls1Var2 == null || z72Var == null || textureView == null || (matrixM143103a = new y72(ls1Var2, ls1Var).m143103a(z72Var)) == null) {
            return;
        }
        textureView.setTransform(matrixM143103a);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136656a(gc1.C21663a c21663a) {
        sk2.m140759e(this, c21663a);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136657a(gc1.C21665c c21665c, gc1.C21665c c21665c2, int i3) {
        sk2.m140760f(this, c21665c, c21665c2, i3);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136658a(C22280py c22280py) {
        sk2.m140761g(this, c22280py);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136659a(rr0 rr0Var, int i3) {
        sk2.m140762h(this, rr0Var, i3);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136660a(sz1 sz1Var) {
        sk2.m140763i(this, sz1Var);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136661a(t20 t20Var) {
        sk2.m140764j(this, t20Var);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136662a(ur0 ur0Var) {
        sk2.m140765k(this, ur0Var);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136663a(C22580us c22580us) {
        sk2.m140766l(this, c22580us);
    }

    /* JADX INFO: renamed from: a */
    public final void m142675a(@Nullable z72 z72Var) {
        this.f160794d = z72Var;
        TextureView textureView = this.f160793c;
        if (z72Var == null || textureView == null) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(0.0f, 0.0f, 0.0f, 0.0f);
        textureView.setTransform(matrix);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136664a(boolean z2, int i3) {
        sk2.m140767m(this, z2, i3);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo136665b(t20 t20Var) {
        sk2.m140768n(this, t20Var);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onCues(List list) {
        sk2.m140769o(this, list);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onIsLoadingChanged(boolean z2) {
        sk2.m140770p(this, z2);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onIsPlayingChanged(boolean z2) {
        sk2.m140771q(this, z2);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onPlayWhenReadyChanged(boolean z2, int i3) {
        sk2.m140772r(this, z2, i3);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onPlaybackStateChanged(int i3) {
        sk2.m140773s(this, i3);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
        sk2.m140774t(this, i3);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onPlayerStateChanged(boolean z2, int i3) {
        sk2.m140775u(this, z2, i3);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onRenderedFirstFrame() {
        sk2.m140776v(this);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
        sk2.m140777w(this, z2);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onSurfaceSizeChanged(int i3, int i4) {
        Matrix matrixM143103a;
        ls1 ls1Var = new ls1(i3, i4);
        this.f160792b = ls1Var;
        z72 z72Var = this.f160794d;
        ls1 ls1Var2 = this.f160791a;
        TextureView textureView = this.f160793c;
        if (ls1Var2 == null || z72Var == null || textureView == null || (matrixM143103a = new y72(ls1Var, ls1Var2).m143103a(z72Var)) == null) {
            return;
        }
        textureView.setTransform(matrixM143103a);
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public /* synthetic */ void onVolumeChanged(float f3) {
        sk2.m140779y(this, f3);
    }
}

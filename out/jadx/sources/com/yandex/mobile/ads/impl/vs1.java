package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class vs1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final si0 f160290a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qi0 f160291b;

    public vs1(@NotNull si0 viewHolderManager) {
        Intrinsics.m151744j(viewHolderManager, "viewHolderManager");
        this.f160290a = viewHolderManager;
        this.f160291b = new qi0();
    }

    /* JADX INFO: renamed from: a */
    public final void m142238a() {
        x32 adUiElements;
        x32 adUiElements2;
        a40 instreamAdView;
        a40 instreamAdView2;
        ri0 ri0VarM140749a = this.f160290a.m140749a();
        if (ri0VarM140749a == null || (instreamAdView2 = ri0VarM140749a.m140343b()) == null) {
            adUiElements = null;
        } else {
            this.f160291b.getClass();
            Intrinsics.m151744j(instreamAdView2, "instreamAdView");
            adUiElements = instreamAdView2.getAdUiElements();
        }
        TextView textViewM142619k = adUiElements != null ? adUiElements.m142619k() : null;
        if (textViewM142619k != null) {
            textViewM142619k.setVisibility(8);
        }
        ri0 ri0VarM140749a2 = this.f160290a.m140749a();
        if (ri0VarM140749a2 == null || (instreamAdView = ri0VarM140749a2.m140343b()) == null) {
            adUiElements2 = null;
        } else {
            this.f160291b.getClass();
            Intrinsics.m151744j(instreamAdView, "instreamAdView");
            adUiElements2 = instreamAdView.getAdUiElements();
        }
        View viewM142620l = adUiElements2 != null ? adUiElements2.m142620l() : null;
        if (viewM142620l != null) {
            viewM142620l.setVisibility(0);
            viewM142620l.setEnabled(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142239a(long j3, long j4) {
        x32 adUiElements;
        a40 instreamAdView;
        ri0 ri0VarM140749a = this.f160290a.m140749a();
        if (ri0VarM140749a == null || (instreamAdView = ri0VarM140749a.m140343b()) == null) {
            adUiElements = null;
        } else {
            this.f160291b.getClass();
            Intrinsics.m151744j(instreamAdView, "instreamAdView");
            adUiElements = instreamAdView.getAdUiElements();
        }
        TextView textViewM142619k = adUiElements != null ? adUiElements.m142619k() : null;
        int i3 = ((int) ((j3 - j4) / ((long) 1000))) + 1;
        if (textViewM142619k != null) {
            textViewM142619k.setText(String.valueOf(i3));
            textViewM142619k.setVisibility(0);
        }
    }
}

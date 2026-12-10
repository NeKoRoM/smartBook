package com.google.android.material.motion;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.view.BackEventCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public final class MaterialBackOrchestrator {

    /* JADX INFO: renamed from: a */
    private final BackCallbackDelegate f83816a = m77077a();

    /* JADX INFO: renamed from: b */
    private final MaterialBackHandler f83817b;

    /* JADX INFO: renamed from: c */
    private final View f83818c;

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class Api33BackCallbackDelegate implements BackCallbackDelegate {

        /* JADX INFO: renamed from: a */
        private OnBackInvokedCallback f83819a;

        private Api33BackCallbackDelegate() {
        }

        @Override // com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public void mo77083a(@NonNull View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f83819a);
            this.f83819a = null;
        }

        @Override // com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate
        @DoNotInline
        /* JADX INFO: renamed from: b */
        public void mo77084b(@NonNull MaterialBackHandler materialBackHandler, @NonNull View view, boolean z2) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f83819a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackMo77085c = mo77085c(materialBackHandler);
                this.f83819a = onBackInvokedCallbackMo77085c;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z2 ? 1000000 : 0, onBackInvokedCallbackMo77085c);
            }
        }

        /* JADX INFO: renamed from: c */
        OnBackInvokedCallback mo77085c(final MaterialBackHandler materialBackHandler) {
            Objects.requireNonNull(materialBackHandler);
            return new OnBackInvokedCallback() { // from class: com.google.android.material.motion.b
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    materialBackHandler.mo75247d();
                }
            };
        }

        /* JADX INFO: renamed from: d */
        boolean m77086d() {
            return this.f83819a != null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static class Api34BackCallbackDelegate extends Api33BackCallbackDelegate {
        private Api34BackCallbackDelegate() {
            super();
        }

        @Override // com.google.android.material.motion.MaterialBackOrchestrator.Api33BackCallbackDelegate
        /* JADX INFO: renamed from: c */
        OnBackInvokedCallback mo77085c(final MaterialBackHandler materialBackHandler) {
            return new OnBackAnimationCallback() { // from class: com.google.android.material.motion.MaterialBackOrchestrator.Api34BackCallbackDelegate.1
                @Override // android.window.OnBackAnimationCallback
                public void onBackCancelled() {
                    if (Api34BackCallbackDelegate.this.m77086d()) {
                        materialBackHandler.mo75248e();
                    }
                }

                @Override // android.window.OnBackInvokedCallback
                public void onBackInvoked() {
                    materialBackHandler.mo75247d();
                }

                @Override // android.window.OnBackAnimationCallback
                public void onBackProgressed(BackEvent backEvent) {
                    if (Api34BackCallbackDelegate.this.m77086d()) {
                        materialBackHandler.mo75245c(new BackEventCompat(backEvent));
                    }
                }

                @Override // android.window.OnBackAnimationCallback
                public void onBackStarted(BackEvent backEvent) {
                    if (Api34BackCallbackDelegate.this.m77086d()) {
                        materialBackHandler.mo75244b(new BackEventCompat(backEvent));
                    }
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private interface BackCallbackDelegate {
        /* JADX INFO: renamed from: a */
        void mo77083a(View view);

        /* JADX INFO: renamed from: b */
        void mo77084b(MaterialBackHandler materialBackHandler, View view, boolean z2);
    }

    public MaterialBackOrchestrator(MaterialBackHandler materialBackHandler, View view) {
        this.f83817b = materialBackHandler;
        this.f83818c = view;
    }

    /* JADX INFO: renamed from: a */
    private static BackCallbackDelegate m77077a() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            return new Api34BackCallbackDelegate();
        }
        if (i3 >= 33) {
            return new Api33BackCallbackDelegate();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private void m77078d(boolean z2) {
        BackCallbackDelegate backCallbackDelegate = this.f83816a;
        if (backCallbackDelegate != null) {
            backCallbackDelegate.mo77084b(this.f83817b, this.f83818c, z2);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m77079b() {
        return this.f83816a != null;
    }

    /* JADX INFO: renamed from: c */
    public void m77080c() {
        m77078d(false);
    }

    /* JADX INFO: renamed from: e */
    public void m77081e() {
        m77078d(true);
    }

    /* JADX INFO: renamed from: f */
    public void m77082f() {
        BackCallbackDelegate backCallbackDelegate = this.f83816a;
        if (backCallbackDelegate != null) {
            backCallbackDelegate.mo77083a(this.f83818c);
        }
    }
}

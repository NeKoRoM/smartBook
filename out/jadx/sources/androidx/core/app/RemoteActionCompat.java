package androidx.core.app;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteActionCompat implements VersionedParcelable {

    /* JADX INFO: renamed from: a */
    public IconCompat f35357a;

    /* JADX INFO: renamed from: b */
    public CharSequence f35358b;

    /* JADX INFO: renamed from: c */
    public CharSequence f35359c;

    /* JADX INFO: renamed from: d */
    public PendingIntent f35360d;

    /* JADX INFO: renamed from: e */
    public boolean f35361e;

    /* JADX INFO: renamed from: f */
    public boolean f35362f;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static RemoteAction m26829a(Icon icon, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
            return new RemoteAction(icon, charSequence, charSequence2, pendingIntent);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static PendingIntent m26830b(RemoteAction remoteAction) {
            return remoteAction.getActionIntent();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static CharSequence m26831c(RemoteAction remoteAction) {
            return remoteAction.getContentDescription();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Icon m26832d(RemoteAction remoteAction) {
            return remoteAction.getIcon();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static CharSequence m26833e(RemoteAction remoteAction) {
            return remoteAction.getTitle();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static boolean m26834f(RemoteAction remoteAction) {
            return remoteAction.isEnabled();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m26835g(RemoteAction remoteAction, boolean z2) {
            remoteAction.setEnabled(z2);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26836a(RemoteAction remoteAction, boolean z2) {
            remoteAction.setShouldShowIcon(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m26837b(RemoteAction remoteAction) {
            return remoteAction.shouldShowIcon();
        }
    }

    @RestrictTo
    public RemoteActionCompat() {
    }
}

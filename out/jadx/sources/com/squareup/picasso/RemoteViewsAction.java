package com.squareup.picasso;

import android.app.Notification;
import android.app.NotificationManager;
import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes9.dex */
abstract class RemoteViewsAction extends Action<RemoteViewsTarget> {

    /* JADX INFO: renamed from: m */
    final RemoteViews f131070m;

    /* JADX INFO: renamed from: n */
    final int f131071n;

    /* JADX INFO: renamed from: o */
    Callback f131072o;

    /* JADX INFO: renamed from: p */
    private RemoteViewsTarget f131073p;

    /* JADX INFO: loaded from: classes12.dex */
    static class AppWidgetAction extends RemoteViewsAction {

        /* JADX INFO: renamed from: q */
        private final int[] f131074q;

        @Override // com.squareup.picasso.RemoteViewsAction, com.squareup.picasso.Action
        /* JADX INFO: renamed from: k */
        /* bridge */ /* synthetic */ Object mo119508k() {
            return super.mo119508k();
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        /* JADX INFO: renamed from: p */
        void mo119617p() {
            AppWidgetManager.getInstance(this.f130909a.f131025e).updateAppWidget(this.f131074q, this.f131070m);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class NotificationAction extends RemoteViewsAction {

        /* JADX INFO: renamed from: q */
        private final int f131075q;

        /* JADX INFO: renamed from: r */
        private final String f131076r;

        /* JADX INFO: renamed from: s */
        private final Notification f131077s;

        @Override // com.squareup.picasso.RemoteViewsAction, com.squareup.picasso.Action
        /* JADX INFO: renamed from: k */
        /* bridge */ /* synthetic */ Object mo119508k() {
            return super.mo119508k();
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        /* JADX INFO: renamed from: p */
        void mo119617p() {
            ((NotificationManager) Utils.m119677n(this.f130909a.f131025e, "notification")).notify(this.f131076r, this.f131075q, this.f131077s);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class RemoteViewsTarget {

        /* JADX INFO: renamed from: a */
        final RemoteViews f131078a;

        /* JADX INFO: renamed from: b */
        final int f131079b;

        RemoteViewsTarget(RemoteViews remoteViews, int i3) {
            this.f131078a = remoteViews;
            this.f131079b = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RemoteViewsTarget remoteViewsTarget = (RemoteViewsTarget) obj;
            return this.f131079b == remoteViewsTarget.f131079b && this.f131078a.equals(remoteViewsTarget.f131078a);
        }

        public int hashCode() {
            return (this.f131078a.hashCode() * 31) + this.f131079b;
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: a */
    void mo119498a() {
        super.mo119498a();
        if (this.f131072o != null) {
            this.f131072o = null;
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: b */
    void mo119499b(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        this.f131070m.setImageViewBitmap(this.f131071n, bitmap);
        mo119617p();
        Callback callback = this.f131072o;
        if (callback != null) {
            callback.onSuccess();
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: c */
    public void mo119500c(Exception exc) {
        int i3 = this.f130915g;
        if (i3 != 0) {
            m119616o(i3);
        }
        Callback callback = this.f131072o;
        if (callback != null) {
            callback.mo119543a(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public RemoteViewsTarget mo119508k() {
        if (this.f131073p == null) {
            this.f131073p = new RemoteViewsTarget(this.f131070m, this.f131071n);
        }
        return this.f131073p;
    }

    /* JADX INFO: renamed from: o */
    void m119616o(int i3) {
        this.f131070m.setImageViewResource(this.f131071n, i3);
        mo119617p();
    }

    /* JADX INFO: renamed from: p */
    abstract void mo119617p();
}

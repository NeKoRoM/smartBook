package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.media.R;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationCompat {

    @RequiresApi
    private static class Api15Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m31711a(RemoteViews remoteViews, int i3, CharSequence charSequence) {
            remoteViews.setContentDescription(i3, charSequence);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.MediaStyle m31712a() {
            return new Notification.MediaStyle();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.MediaStyle m31713b(Notification.MediaStyle mediaStyle, int[] iArr, MediaSessionCompat.Token token) {
            if (iArr != null) {
                m31716e(mediaStyle, iArr);
            }
            if (token != null) {
                m31714c(mediaStyle, (MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m31714c(Notification.MediaStyle mediaStyle, MediaSession.Token token) {
            mediaStyle.setMediaSession(token);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m31715d(Notification.Builder builder, Notification.MediaStyle mediaStyle) {
            builder.setStyle(mediaStyle);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m31716e(Notification.MediaStyle mediaStyle, int... iArr) {
            mediaStyle.setShowActionsInCompactView(iArr);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.DecoratedMediaCustomViewStyle m31717a() {
            return new Notification.DecoratedMediaCustomViewStyle();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class DecoratedMediaCustomViewStyle extends MediaStyle {
        /* JADX INFO: renamed from: v */
        private void m31718v(RemoteViews remoteViews) {
            remoteViews.setInt(R.id.f38755f, "setBackgroundColor", this.f35285a.m26591d() != 0 ? this.f35285a.m26591d() : this.f35285a.f35237a.getResources().getColor(R.color.f38749a));
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                Api21Impl.m31715d(notificationBuilderWithBuilderAccessor.mo26462a(), Api21Impl.m31713b(Api24Impl.m31717a(), this.f38772e, this.f38773f));
            } else {
                super.mo26544b(notificationBuilderWithBuilderAccessor);
            }
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: m */
        public RemoteViews mo26666m(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsM26590c = this.f35285a.m26590c() != null ? this.f35285a.m26590c() : this.f35285a.m26592e();
            if (remoteViewsM26590c == null) {
                return null;
            }
            RemoteViews remoteViewsM31722q = m31722q();
            m26701d(remoteViewsM31722q, remoteViewsM26590c);
            m31718v(remoteViewsM31722q);
            return remoteViewsM31722q;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: n */
        public RemoteViews mo26667n(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            boolean z2 = this.f35285a.m26592e() != null;
            if (!z2 && this.f35285a.m26590c() == null) {
                return null;
            }
            RemoteViews remoteViewsM31723r = m31723r();
            if (z2) {
                m26701d(remoteViewsM31723r, this.f35285a.m26592e());
            }
            m31718v(remoteViewsM31723r);
            return remoteViewsM31723r;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: o */
        public RemoteViews mo26668o(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsM26594g = this.f35285a.m26594g() != null ? this.f35285a.m26594g() : this.f35285a.m26592e();
            if (remoteViewsM26594g == null) {
                return null;
            }
            RemoteViews remoteViewsM31722q = m31722q();
            m26701d(remoteViewsM31722q, remoteViewsM26594g);
            m31718v(remoteViewsM31722q);
            return remoteViewsM31722q;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        /* JADX INFO: renamed from: t */
        int mo31719t(int i3) {
            return i3 <= 3 ? R.layout.f38761e : R.layout.f38759c;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        /* JADX INFO: renamed from: u */
        int mo31720u() {
            return this.f35285a.m26592e() != null ? R.layout.f38763g : super.mo31720u();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class MediaStyle extends androidx.core.app.NotificationCompat.Style {

        /* JADX INFO: renamed from: e */
        int[] f38772e;

        /* JADX INFO: renamed from: f */
        MediaSessionCompat.Token f38773f;

        /* JADX INFO: renamed from: g */
        boolean f38774g;

        /* JADX INFO: renamed from: h */
        PendingIntent f38775h;

        /* JADX INFO: renamed from: s */
        private RemoteViews m31721s(androidx.core.app.NotificationCompat.Action action) {
            boolean z2 = action.m26499a() == null;
            RemoteViews remoteViews = new RemoteViews(this.f35285a.f35237a.getPackageName(), R.layout.f38757a);
            remoteViews.setImageViewResource(R.id.f38750a, action.m26502d());
            if (!z2) {
                remoteViews.setOnClickPendingIntent(R.id.f38750a, action.m26499a());
            }
            Api15Impl.m31711a(remoteViews, R.id.f38750a, action.m26507i());
            return remoteViews;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Api21Impl.m31715d(notificationBuilderWithBuilderAccessor.mo26462a(), Api21Impl.m31713b(Api21Impl.m31712a(), this.f38772e, this.f38773f));
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: m */
        public RemoteViews mo26666m(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: n */
        public RemoteViews mo26667n(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX INFO: renamed from: q */
        RemoteViews m31722q() {
            int iMin = Math.min(this.f35285a.f35238b.size(), 5);
            RemoteViews remoteViewsM26700c = m26700c(false, mo31719t(iMin), false);
            remoteViewsM26700c.removeAllViews(R.id.f38753d);
            if (iMin > 0) {
                for (int i3 = 0; i3 < iMin; i3++) {
                    remoteViewsM26700c.addView(R.id.f38753d, m31721s((androidx.core.app.NotificationCompat.Action) this.f35285a.f35238b.get(i3)));
                }
            }
            if (this.f38774g) {
                remoteViewsM26700c.setViewVisibility(R.id.f38751b, 0);
                remoteViewsM26700c.setInt(R.id.f38751b, "setAlpha", this.f35285a.f35237a.getResources().getInteger(R.integer.f38756a));
                remoteViewsM26700c.setOnClickPendingIntent(R.id.f38751b, this.f38775h);
            } else {
                remoteViewsM26700c.setViewVisibility(R.id.f38751b, 8);
            }
            return remoteViewsM26700c;
        }

        /* JADX INFO: renamed from: r */
        RemoteViews m31723r() {
            RemoteViews remoteViewsM26700c = m26700c(false, mo31720u(), true);
            int size = this.f35285a.f35238b.size();
            int[] iArr = this.f38772e;
            int iMin = iArr == null ? 0 : Math.min(iArr.length, 3);
            remoteViewsM26700c.removeAllViews(R.id.f38753d);
            if (iMin > 0) {
                for (int i3 = 0; i3 < iMin; i3++) {
                    if (i3 >= size) {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i3), Integer.valueOf(size - 1)));
                    }
                    remoteViewsM26700c.addView(R.id.f38753d, m31721s((androidx.core.app.NotificationCompat.Action) this.f35285a.f35238b.get(this.f38772e[i3])));
                }
            }
            if (this.f38774g) {
                remoteViewsM26700c.setViewVisibility(R.id.f38752c, 8);
                remoteViewsM26700c.setViewVisibility(R.id.f38751b, 0);
                remoteViewsM26700c.setOnClickPendingIntent(R.id.f38751b, this.f38775h);
                remoteViewsM26700c.setInt(R.id.f38751b, "setAlpha", this.f35285a.f35237a.getResources().getInteger(R.integer.f38756a));
            } else {
                remoteViewsM26700c.setViewVisibility(R.id.f38752c, 0);
                remoteViewsM26700c.setViewVisibility(R.id.f38751b, 8);
            }
            return remoteViewsM26700c;
        }

        /* JADX INFO: renamed from: t */
        int mo31719t(int i3) {
            return i3 <= 3 ? R.layout.f38760d : R.layout.f38758b;
        }

        /* JADX INFO: renamed from: u */
        int mo31720u() {
            return R.layout.f38762f;
        }
    }
}

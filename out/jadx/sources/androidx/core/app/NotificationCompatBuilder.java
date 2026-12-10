package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.ArraySet;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {

    /* JADX INFO: renamed from: a */
    private final Context f35303a;

    /* JADX INFO: renamed from: b */
    private final Notification.Builder f35304b;

    /* JADX INFO: renamed from: c */
    private final NotificationCompat.Builder f35305c;

    /* JADX INFO: renamed from: d */
    private RemoteViews f35306d;

    /* JADX INFO: renamed from: e */
    private RemoteViews f35307e;

    /* JADX INFO: renamed from: f */
    private final List f35308f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private final Bundle f35309g = new Bundle();

    /* JADX INFO: renamed from: h */
    private int f35310h;

    /* JADX INFO: renamed from: i */
    private RemoteViews f35311i;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api20Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Builder m26721a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Action.Builder m26722b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Notification.Action.Builder m26723c(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Notification.Action m26724d(Notification.Action.Builder builder) {
            return builder.build();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static Notification.Action.Builder m26725e(int i3, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i3, charSequence, pendingIntent);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static String m26726f(Notification notification) {
            return notification.getGroup();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static Notification.Builder m26727g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static Notification.Builder m26728h(Notification.Builder builder, boolean z2) {
            return builder.setGroupSummary(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static Notification.Builder m26729i(Notification.Builder builder, boolean z2) {
            return builder.setLocalOnly(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static Notification.Builder m26730j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Builder m26731a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Builder m26732b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Notification.Builder m26733c(Notification.Builder builder, int i3) {
            return builder.setColor(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Notification.Builder m26734d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static Notification.Builder m26735e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static Notification.Builder m26736f(Notification.Builder builder, int i3) {
            return builder.setVisibility(i3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m26737a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Builder m26738b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Notification.Builder m26739c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m26740a(Notification.Action.Builder builder, boolean z2) {
            return builder.setAllowGeneratedReplies(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Builder m26741b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Notification.Builder m26742c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Notification.Builder m26743d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static Notification.Builder m26744e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Builder m26745a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Builder m26746b(Notification.Builder builder, int i3) {
            return builder.setBadgeIconType(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Notification.Builder m26747c(Notification.Builder builder, boolean z2) {
            return builder.setColorized(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Notification.Builder m26748d(Notification.Builder builder, int i3) {
            return builder.setGroupAlertBehavior(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static Notification.Builder m26749e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static Notification.Builder m26750f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static Notification.Builder m26751g(Notification.Builder builder, long j3) {
            return builder.setTimeoutAfter(j3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Builder m26752a(Notification.Builder builder, android.app.Person person) {
            return builder.addPerson(person);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Action.Builder m26753b(Notification.Action.Builder builder, int i3) {
            return builder.setSemanticAction(i3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Builder m26754a(Notification.Builder builder, boolean z2) {
            return builder.setAllowSystemGeneratedContextualActions(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Builder m26755b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Notification.Action.Builder m26756c(Notification.Action.Builder builder, boolean z2) {
            return builder.setContextual(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Notification.Builder m26757d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m26758a(Notification.Action.Builder builder, boolean z2) {
            return builder.setAuthenticationRequired(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.Builder m26759b(Notification.Builder builder, int i3) {
            return builder.setForegroundServiceBehavior(i3);
        }
    }

    NotificationCompatBuilder(NotificationCompat.Builder builder) {
        int i3;
        Object obj;
        this.f35305c = builder;
        Context context = builder.f35237a;
        this.f35303a = context;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            this.f35304b = Api26Impl.m26745a(context, builder.f35224L);
        } else {
            this.f35304b = new Notification.Builder(builder.f35237a);
        }
        Notification notification = builder.f35233U;
        this.f35304b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, builder.f35245i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(builder.f35241e).setContentText(builder.f35242f).setContentInfo(builder.f35247k).setContentIntent(builder.f35243g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(builder.f35244h, (notification.flags & 128) != 0).setNumber(builder.f35248l).setProgress(builder.f35257u, builder.f35258v, builder.f35259w);
        if (i4 < 23) {
            Notification.Builder builder2 = this.f35304b;
            IconCompat iconCompat = builder.f35246j;
            builder2.setLargeIcon(iconCompat == null ? null : iconCompat.m27227m());
        } else {
            Notification.Builder builder3 = this.f35304b;
            IconCompat iconCompat2 = builder.f35246j;
            Api23Impl.m26738b(builder3, iconCompat2 == null ? null : iconCompat2.m27238z(context));
        }
        this.f35304b.setSubText(builder.f35254r).setUsesChronometer(builder.f35251o).setPriority(builder.f35249m);
        NotificationCompat.Style style = builder.f35253q;
        if (style instanceof NotificationCompat.CallStyle) {
            Iterator it = ((NotificationCompat.CallStyle) style).m26628q().iterator();
            while (it.hasNext()) {
                m26714b((NotificationCompat.Action) it.next());
            }
        } else {
            Iterator it2 = builder.f35238b.iterator();
            while (it2.hasNext()) {
                m26714b((NotificationCompat.Action) it2.next());
            }
        }
        Bundle bundle = builder.f35217E;
        if (bundle != null) {
            this.f35309g.putAll(bundle);
        }
        int i5 = Build.VERSION.SDK_INT;
        this.f35306d = builder.f35221I;
        this.f35307e = builder.f35222J;
        this.f35304b.setShowWhen(builder.f35250n);
        Api20Impl.m26729i(this.f35304b, builder.f35213A);
        Api20Impl.m26727g(this.f35304b, builder.f35260x);
        Api20Impl.m26730j(this.f35304b, builder.f35262z);
        Api20Impl.m26728h(this.f35304b, builder.f35261y);
        this.f35310h = builder.f35229Q;
        Api21Impl.m26732b(this.f35304b, builder.f35216D);
        Api21Impl.m26733c(this.f35304b, builder.f35218F);
        Api21Impl.m26736f(this.f35304b, builder.f35219G);
        Api21Impl.m26734d(this.f35304b, builder.f35220H);
        Api21Impl.m26735e(this.f35304b, notification.sound, notification.audioAttributes);
        List listM26715e = i5 < 28 ? m26715e(m26716g(builder.f35239c), builder.f35236X) : builder.f35236X;
        if (listM26715e != null && !listM26715e.isEmpty()) {
            Iterator it3 = listM26715e.iterator();
            while (it3.hasNext()) {
                Api21Impl.m26731a(this.f35304b, (String) it3.next());
            }
        }
        this.f35311i = builder.f35223K;
        if (builder.f35240d.size() > 0) {
            Bundle bundle2 = builder.m26593f().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i6 = 0; i6 < builder.f35240d.size(); i6++) {
                bundle4.putBundle(Integer.toString(i6), NotificationCompatJellybean.m26764e((NotificationCompat.Action) builder.f35240d.get(i6)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            builder.m26593f().putBundle("android.car.EXTENSIONS", bundle2);
            this.f35309g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 23 && (obj = builder.f35235W) != null) {
            Api23Impl.m26739c(this.f35304b, obj);
        }
        if (i7 >= 24) {
            this.f35304b.setExtras(builder.f35217E);
            Api24Impl.m26744e(this.f35304b, builder.f35256t);
            RemoteViews remoteViews = builder.f35221I;
            if (remoteViews != null) {
                Api24Impl.m26742c(this.f35304b, remoteViews);
            }
            RemoteViews remoteViews2 = builder.f35222J;
            if (remoteViews2 != null) {
                Api24Impl.m26741b(this.f35304b, remoteViews2);
            }
            RemoteViews remoteViews3 = builder.f35223K;
            if (remoteViews3 != null) {
                Api24Impl.m26743d(this.f35304b, remoteViews3);
            }
        }
        if (i7 >= 26) {
            Api26Impl.m26746b(this.f35304b, builder.f35225M);
            Api26Impl.m26749e(this.f35304b, builder.f35255s);
            Api26Impl.m26750f(this.f35304b, builder.f35226N);
            Api26Impl.m26751g(this.f35304b, builder.f35228P);
            Api26Impl.m26748d(this.f35304b, builder.f35229Q);
            if (builder.f35215C) {
                Api26Impl.m26747c(this.f35304b, builder.f35214B);
            }
            if (!TextUtils.isEmpty(builder.f35224L)) {
                this.f35304b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i7 >= 28) {
            Iterator it4 = builder.f35239c.iterator();
            while (it4.hasNext()) {
                Api28Impl.m26752a(this.f35304b, ((Person) it4.next()).m26815i());
            }
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            Api29Impl.m26754a(this.f35304b, builder.f35231S);
            Api29Impl.m26755b(this.f35304b, NotificationCompat.BubbleMetadata.m26555k(builder.f35232T));
            LocusIdCompat locusIdCompat = builder.f35227O;
            if (locusIdCompat != null) {
                Api29Impl.m26757d(this.f35304b, locusIdCompat.m26921b());
            }
        }
        if (i8 >= 31 && (i3 = builder.f35230R) != 0) {
            Api31Impl.m26759b(this.f35304b, i3);
        }
        if (builder.f35234V) {
            if (this.f35305c.f35261y) {
                this.f35310h = 2;
            } else {
                this.f35310h = 1;
            }
            this.f35304b.setVibrate(null);
            this.f35304b.setSound(null);
            int i9 = notification.defaults & (-4);
            notification.defaults = i9;
            this.f35304b.setDefaults(i9);
            if (i8 >= 26) {
                if (TextUtils.isEmpty(this.f35305c.f35260x)) {
                    Api20Impl.m26727g(this.f35304b, NotificationCompat.GROUP_KEY_SILENT);
                }
                Api26Impl.m26748d(this.f35304b, this.f35310h);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m26714b(NotificationCompat.Action action) {
        int i3 = Build.VERSION.SDK_INT;
        IconCompat iconCompatM26503e = action.m26503e();
        Notification.Action.Builder builderM26737a = i3 >= 23 ? Api23Impl.m26737a(iconCompatM26503e != null ? iconCompatM26503e.m27237y() : null, action.m26507i(), action.m26499a()) : Api20Impl.m26725e(iconCompatM26503e != null ? iconCompatM26503e.m27228n() : 0, action.m26507i(), action.m26499a());
        if (action.m26504f() != null) {
            for (android.app.RemoteInput remoteInput : RemoteInput.m26839b(action.m26504f())) {
                Api20Impl.m26723c(builderM26737a, remoteInput);
            }
        }
        Bundle bundle = action.m26501c() != null ? new Bundle(action.m26501c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", action.m26500b());
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 24) {
            Api24Impl.m26740a(builderM26737a, action.m26500b());
        }
        bundle.putInt("android.support.action.semanticAction", action.m26505g());
        if (i4 >= 28) {
            Api28Impl.m26753b(builderM26737a, action.m26505g());
        }
        if (i4 >= 29) {
            Api29Impl.m26756c(builderM26737a, action.m26509k());
        }
        if (i4 >= 31) {
            Api31Impl.m26758a(builderM26737a, action.m26508j());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", action.m26506h());
        Api20Impl.m26722b(builderM26737a, bundle);
        Api20Impl.m26721a(this.f35304b, Api20Impl.m26724d(builderM26737a));
    }

    /* JADX INFO: renamed from: e */
    private static List m26715e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        ArraySet arraySet = new ArraySet(list.size() + list2.size());
        arraySet.addAll(list);
        arraySet.addAll(list2);
        return new ArrayList(arraySet);
    }

    /* JADX INFO: renamed from: g */
    private static List m26716g(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Person) it.next()).m26814h());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private void m26717h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    /* JADX INFO: renamed from: a */
    public Notification.Builder mo26462a() {
        return this.f35304b;
    }

    /* JADX INFO: renamed from: c */
    public Notification m26718c() {
        Bundle extras;
        RemoteViews remoteViewsMo26668o;
        RemoteViews remoteViewsMo26666m;
        NotificationCompat.Style style = this.f35305c.f35253q;
        if (style != null) {
            style.mo26544b(this);
        }
        RemoteViews remoteViewsMo26667n = style != null ? style.mo26667n(this) : null;
        Notification notificationM26719d = m26719d();
        if (remoteViewsMo26667n != null) {
            notificationM26719d.contentView = remoteViewsMo26667n;
        } else {
            RemoteViews remoteViews = this.f35305c.f35221I;
            if (remoteViews != null) {
                notificationM26719d.contentView = remoteViews;
            }
        }
        if (style != null && (remoteViewsMo26666m = style.mo26666m(this)) != null) {
            notificationM26719d.bigContentView = remoteViewsMo26666m;
        }
        if (style != null && (remoteViewsMo26668o = this.f35305c.f35253q.mo26668o(this)) != null) {
            notificationM26719d.headsUpContentView = remoteViewsMo26668o;
        }
        if (style != null && (extras = NotificationCompat.getExtras(notificationM26719d)) != null) {
            style.mo26552a(extras);
        }
        return notificationM26719d;
    }

    /* JADX INFO: renamed from: d */
    protected Notification m26719d() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            return this.f35304b.build();
        }
        if (i3 >= 24) {
            Notification notificationBuild = this.f35304b.build();
            if (this.f35310h != 0) {
                if (Api20Impl.m26726f(notificationBuild) != null && (notificationBuild.flags & 512) != 0 && this.f35310h == 2) {
                    m26717h(notificationBuild);
                }
                if (Api20Impl.m26726f(notificationBuild) != null && (notificationBuild.flags & 512) == 0 && this.f35310h == 1) {
                    m26717h(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.f35304b.setExtras(this.f35309g);
        Notification notificationBuild2 = this.f35304b.build();
        RemoteViews remoteViews = this.f35306d;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f35307e;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f35311i;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.f35310h != 0) {
            if (Api20Impl.m26726f(notificationBuild2) != null && (notificationBuild2.flags & 512) != 0 && this.f35310h == 2) {
                m26717h(notificationBuild2);
            }
            if (Api20Impl.m26726f(notificationBuild2) != null && (notificationBuild2.flags & 512) == 0 && this.f35310h == 1) {
                m26717h(notificationBuild2);
            }
        }
        return notificationBuild2;
    }

    /* JADX INFO: renamed from: f */
    Context m26720f() {
        return this.f35303a;
    }
}

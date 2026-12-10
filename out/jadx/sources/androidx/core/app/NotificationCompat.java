package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.LocusId;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import androidx.core.content.ContextCompat;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.text.BidiFormatter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class NotificationCompat {
    public static final int BADGE_ICON_LARGE = 2;
    public static final int BADGE_ICON_NONE = 0;
    public static final int BADGE_ICON_SMALL = 1;
    public static final String CATEGORY_ALARM = "alarm";
    public static final String CATEGORY_CALL = "call";
    public static final String CATEGORY_EMAIL = "email";
    public static final String CATEGORY_ERROR = "err";
    public static final String CATEGORY_EVENT = "event";
    public static final String CATEGORY_LOCATION_SHARING = "location_sharing";
    public static final String CATEGORY_MESSAGE = "msg";
    public static final String CATEGORY_MISSED_CALL = "missed_call";
    public static final String CATEGORY_NAVIGATION = "navigation";
    public static final String CATEGORY_PROGRESS = "progress";
    public static final String CATEGORY_PROMO = "promo";
    public static final String CATEGORY_RECOMMENDATION = "recommendation";
    public static final String CATEGORY_REMINDER = "reminder";
    public static final String CATEGORY_SERVICE = "service";
    public static final String CATEGORY_SOCIAL = "social";
    public static final String CATEGORY_STATUS = "status";
    public static final String CATEGORY_STOPWATCH = "stopwatch";
    public static final String CATEGORY_SYSTEM = "sys";
    public static final String CATEGORY_TRANSPORT = "transport";
    public static final String CATEGORY_WORKOUT = "workout";

    @ColorInt
    public static final int COLOR_DEFAULT = 0;
    public static final int DEFAULT_ALL = -1;
    public static final int DEFAULT_LIGHTS = 4;
    public static final int DEFAULT_SOUND = 1;
    public static final int DEFAULT_VIBRATE = 2;

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_ANSWER_COLOR = "android.answerColor";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_ANSWER_INTENT = "android.answerIntent";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_AUDIO_CONTENTS_URI = "android.audioContents";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_BACKGROUND_IMAGE_URI = "android.backgroundImageUri";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_BIG_TEXT = "android.bigText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_IS_VIDEO = "android.callIsVideo";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_PERSON = "android.callPerson";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_PERSON_COMPAT = "android.callPersonCompat";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_TYPE = "android.callType";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CHANNEL_GROUP_ID = "android.intent.extra.CHANNEL_GROUP_ID";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CHANNEL_ID = "android.intent.extra.CHANNEL_ID";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CHRONOMETER_COUNT_DOWN = "android.chronometerCountDown";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_COLORIZED = "android.colorized";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_COMPACT_ACTIONS = "android.compactActions";
    public static final String EXTRA_COMPAT_TEMPLATE = "androidx.core.app.extra.COMPAT_TEMPLATE";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CONVERSATION_TITLE = "android.conversationTitle";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_DECLINE_COLOR = "android.declineColor";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_DECLINE_INTENT = "android.declineIntent";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_HANG_UP_INTENT = "android.hangUpIntent";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_HIDDEN_CONVERSATION_TITLE = "android.hiddenConversationTitle";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_HISTORIC_MESSAGES = "android.messages.historic";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_INFO_TEXT = "android.infoText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_IS_GROUP_CONVERSATION = "android.isGroupConversation";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_LARGE_ICON = "android.largeIcon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_LARGE_ICON_BIG = "android.largeIcon.big";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_MEDIA_SESSION = "android.mediaSession";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_MESSAGES = "android.messages";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_MESSAGING_STYLE_USER = "android.messagingStyleUser";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_NOTIFICATION_ID = "android.intent.extra.NOTIFICATION_ID";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_NOTIFICATION_TAG = "android.intent.extra.NOTIFICATION_TAG";

    @SuppressLint({"ActionValue"})
    @Deprecated
    public static final String EXTRA_PEOPLE = "android.people";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PEOPLE_LIST = "android.people.list";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PICTURE = "android.picture";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PICTURE_CONTENT_DESCRIPTION = "android.pictureContentDescription";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PICTURE_ICON = "android.pictureIcon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PROGRESS = "android.progress";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PROGRESS_INDETERMINATE = "android.progressIndeterminate";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PROGRESS_MAX = "android.progressMax";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_REMOTE_INPUT_HISTORY = "android.remoteInputHistory";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SELF_DISPLAY_NAME = "android.selfDisplayName";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SHOW_BIG_PICTURE_WHEN_COLLAPSED = "android.showBigPictureWhenCollapsed";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SHOW_CHRONOMETER = "android.showChronometer";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SHOW_WHEN = "android.showWhen";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SMALL_ICON = "android.icon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SUB_TEXT = "android.subText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SUMMARY_TEXT = "android.summaryText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TEMPLATE = "android.template";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TEXT = "android.text";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TEXT_LINES = "android.textLines";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TITLE = "android.title";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TITLE_BIG = "android.title.big";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_VERIFICATION_ICON = "android.verificationIcon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_VERIFICATION_ICON_COMPAT = "android.verificationIconCompat";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_VERIFICATION_TEXT = "android.verificationText";
    public static final int FLAG_AUTO_CANCEL = 16;
    public static final int FLAG_BUBBLE = 4096;
    public static final int FLAG_FOREGROUND_SERVICE = 64;
    public static final int FLAG_GROUP_SUMMARY = 512;

    @Deprecated
    public static final int FLAG_HIGH_PRIORITY = 128;
    public static final int FLAG_INSISTENT = 4;
    public static final int FLAG_LOCAL_ONLY = 256;
    public static final int FLAG_NO_CLEAR = 32;
    public static final int FLAG_ONGOING_EVENT = 2;
    public static final int FLAG_ONLY_ALERT_ONCE = 8;
    public static final int FLAG_SHOW_LIGHTS = 1;
    public static final int FOREGROUND_SERVICE_DEFAULT = 0;
    public static final int FOREGROUND_SERVICE_DEFERRED = 2;
    public static final int FOREGROUND_SERVICE_IMMEDIATE = 1;
    public static final int GROUP_ALERT_ALL = 0;
    public static final int GROUP_ALERT_CHILDREN = 2;
    public static final int GROUP_ALERT_SUMMARY = 1;
    public static final String GROUP_KEY_SILENT = "silent";

    @SuppressLint({"ActionValue"})
    public static final String INTENT_CATEGORY_NOTIFICATION_PREFERENCES = "android.intent.category.NOTIFICATION_PREFERENCES";

    @RestrictTo
    public static final int MAX_ACTION_BUTTONS = 3;
    public static final int PRIORITY_DEFAULT = 0;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_LOW = -1;
    public static final int PRIORITY_MAX = 2;
    public static final int PRIORITY_MIN = -2;
    public static final int STREAM_DEFAULT = -1;
    private static final String TAG = "NotifCompat";
    public static final int VISIBILITY_PRIVATE = 0;
    public static final int VISIBILITY_PUBLIC = 1;
    public static final int VISIBILITY_SECRET = -1;

    /* JADX INFO: loaded from: classes3.dex */
    public static class Action {

        /* JADX INFO: renamed from: a */
        final Bundle f35167a;

        /* JADX INFO: renamed from: b */
        private IconCompat f35168b;

        /* JADX INFO: renamed from: c */
        private final RemoteInput[] f35169c;

        /* JADX INFO: renamed from: d */
        private final RemoteInput[] f35170d;

        /* JADX INFO: renamed from: e */
        private boolean f35171e;

        /* JADX INFO: renamed from: f */
        boolean f35172f;

        /* JADX INFO: renamed from: g */
        private final int f35173g;

        /* JADX INFO: renamed from: h */
        private final boolean f35174h;

        /* JADX INFO: renamed from: i */
        public int f35175i;

        /* JADX INFO: renamed from: j */
        public CharSequence f35176j;

        /* JADX INFO: renamed from: k */
        public PendingIntent f35177k;

        /* JADX INFO: renamed from: l */
        private boolean f35178l;

        /* JADX INFO: loaded from: classes13.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private final IconCompat f35179a;

            /* JADX INFO: renamed from: b */
            private final CharSequence f35180b;

            /* JADX INFO: renamed from: c */
            private final PendingIntent f35181c;

            /* JADX INFO: renamed from: d */
            private boolean f35182d;

            /* JADX INFO: renamed from: e */
            private final Bundle f35183e;

            /* JADX INFO: renamed from: f */
            private ArrayList f35184f;

            /* JADX INFO: renamed from: g */
            private int f35185g;

            /* JADX INFO: renamed from: h */
            private boolean f35186h;

            /* JADX INFO: renamed from: i */
            private boolean f35187i;

            /* JADX INFO: renamed from: j */
            private boolean f35188j;

            /* JADX INFO: loaded from: classes12.dex */
            @RequiresApi
            static class Api20Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static Bundle m26512a(Notification.Action action) {
                    return action.getExtras();
                }

                @DoNotInline
                /* JADX INFO: renamed from: b */
                static android.app.RemoteInput[] m26513b(Notification.Action action) {
                    return action.getRemoteInputs();
                }
            }

            @RequiresApi
            static class Api23Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static Icon m26514a(Notification.Action action) {
                    return action.getIcon();
                }
            }

            @RequiresApi
            static class Api24Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static boolean m26515a(Notification.Action action) {
                    return action.getAllowGeneratedReplies();
                }
            }

            /* JADX INFO: loaded from: classes3.dex */
            @RequiresApi
            static class Api28Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static int m26516a(Notification.Action action) {
                    return action.getSemanticAction();
                }
            }

            /* JADX INFO: loaded from: classes12.dex */
            @RequiresApi
            static class Api29Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static boolean m26517a(Notification.Action action) {
                    return action.isContextual();
                }
            }

            @RequiresApi
            static class Api31Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static boolean m26518a(Notification.Action action) {
                    return action.isAuthenticationRequired();
                }
            }

            public Builder(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private Builder(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, boolean z2, int i3, boolean z3, boolean z4, boolean z5) {
                this.f35182d = true;
                this.f35186h = true;
                this.f35179a = iconCompat;
                this.f35180b = Builder.m26576j(charSequence);
                this.f35181c = pendingIntent;
                this.f35183e = bundle;
                this.f35184f = remoteInputArr == null ? null : new ArrayList(Arrays.asList(remoteInputArr));
                this.f35182d = z2;
                this.f35185g = i3;
                this.f35186h = z3;
                this.f35187i = z4;
                this.f35188j = z5;
            }

            /* JADX INFO: renamed from: b */
            private void m26510b() {
                if (this.f35187i && this.f35181c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            /* JADX INFO: renamed from: a */
            public Action m26511a() {
                m26510b();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<RemoteInput> arrayList3 = this.f35184f;
                if (arrayList3 != null) {
                    for (RemoteInput remoteInput : arrayList3) {
                        if (remoteInput.m26847j()) {
                            arrayList.add(remoteInput);
                        } else {
                            arrayList2.add(remoteInput);
                        }
                    }
                }
                return new Action(this.f35179a, this.f35180b, this.f35181c, this.f35183e, arrayList2.isEmpty() ? null : (RemoteInput[]) arrayList2.toArray(new RemoteInput[arrayList2.size()]), arrayList.isEmpty() ? null : (RemoteInput[]) arrayList.toArray(new RemoteInput[arrayList.size()]), this.f35182d, this.f35185g, this.f35186h, this.f35187i, this.f35188j);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        public interface Extender {
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Retention(RetentionPolicy.SOURCE)
        public @interface SemanticAction {
        }

        /* JADX INFO: loaded from: classes11.dex */
        public static final class WearableExtender implements Extender {

            /* JADX INFO: renamed from: a */
            private int f35189a = 1;

            /* JADX INFO: renamed from: b */
            private CharSequence f35190b;

            /* JADX INFO: renamed from: c */
            private CharSequence f35191c;

            /* JADX INFO: renamed from: d */
            private CharSequence f35192d;

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public WearableExtender clone() {
                WearableExtender wearableExtender = new WearableExtender();
                wearableExtender.f35189a = this.f35189a;
                wearableExtender.f35190b = this.f35190b;
                wearableExtender.f35191c = this.f35191c;
                wearableExtender.f35192d = this.f35192d;
                return wearableExtender;
            }
        }

        public Action(int i3, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i3 != 0 ? IconCompat.m27223l(null, "", i3) : null, charSequence, pendingIntent);
        }

        Action(int i3, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z2, int i4, boolean z3, boolean z4, boolean z5) {
            this(i3 != 0 ? IconCompat.m27223l(null, "", i3) : null, charSequence, pendingIntent, bundle, remoteInputArr, remoteInputArr2, z2, i4, z3, z4, z5);
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, (RemoteInput[]) null, true, 0, true, false, false);
        }

        Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z2, int i3, boolean z3, boolean z4, boolean z5) {
            this.f35172f = true;
            this.f35168b = iconCompat;
            if (iconCompat != null && iconCompat.m27230q() == 2) {
                this.f35175i = iconCompat.m27228n();
            }
            this.f35176j = Builder.m26576j(charSequence);
            this.f35177k = pendingIntent;
            this.f35167a = bundle == null ? new Bundle() : bundle;
            this.f35169c = remoteInputArr;
            this.f35170d = remoteInputArr2;
            this.f35171e = z2;
            this.f35173g = i3;
            this.f35172f = z3;
            this.f35174h = z4;
            this.f35178l = z5;
        }

        /* JADX INFO: renamed from: a */
        public PendingIntent m26499a() {
            return this.f35177k;
        }

        /* JADX INFO: renamed from: b */
        public boolean m26500b() {
            return this.f35171e;
        }

        /* JADX INFO: renamed from: c */
        public Bundle m26501c() {
            return this.f35167a;
        }

        /* JADX INFO: renamed from: d */
        public int m26502d() {
            return this.f35175i;
        }

        /* JADX INFO: renamed from: e */
        public IconCompat m26503e() {
            int i3;
            if (this.f35168b == null && (i3 = this.f35175i) != 0) {
                this.f35168b = IconCompat.m27223l(null, "", i3);
            }
            return this.f35168b;
        }

        /* JADX INFO: renamed from: f */
        public RemoteInput[] m26504f() {
            return this.f35169c;
        }

        /* JADX INFO: renamed from: g */
        public int m26505g() {
            return this.f35173g;
        }

        /* JADX INFO: renamed from: h */
        public boolean m26506h() {
            return this.f35172f;
        }

        /* JADX INFO: renamed from: i */
        public CharSequence m26507i() {
            return this.f35176j;
        }

        /* JADX INFO: renamed from: j */
        public boolean m26508j() {
            return this.f35178l;
        }

        /* JADX INFO: renamed from: k */
        public boolean m26509k() {
            return this.f35174h;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api20Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26520a(android.app.RemoteInput remoteInput) {
            return remoteInput.getAllowFreeFormInput();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static CharSequence[] m26521b(android.app.RemoteInput remoteInput) {
            return remoteInput.getChoices();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Bundle m26522c(Notification.Action action) {
            return action.getExtras();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Bundle m26523d(android.app.RemoteInput remoteInput) {
            return remoteInput.getExtras();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static String m26524e(Notification notification) {
            return notification.getGroup();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static CharSequence m26525f(android.app.RemoteInput remoteInput) {
            return remoteInput.getLabel();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static android.app.RemoteInput[] m26526g(Notification.Action action) {
            return action.getRemoteInputs();
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static String m26527h(android.app.RemoteInput remoteInput) {
            return remoteInput.getResultKey();
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static String m26528i(Notification notification) {
            return notification.getSortKey();
        }
    }

    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Icon m26529a(Notification.Action action) {
            return action.getIcon();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26530a(Notification.Action action) {
            return action.getAllowGeneratedReplies();
        }
    }

    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m26531a(Notification notification) {
            return notification.getBadgeIconType();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static String m26532b(Notification notification) {
            return notification.getChannelId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m26533c(Notification notification) {
            return notification.getGroupAlertBehavior();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static CharSequence m26534d(Notification notification) {
            return notification.getSettingsText();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static String m26535e(Notification notification) {
            return notification.getShortcutId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static long m26536f(Notification notification) {
            return notification.getTimeoutAfter();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m26537a(Notification.Action action) {
            return action.getSemanticAction();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26538a(Notification notification) {
            return notification.getAllowSystemGeneratedContextualActions();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Notification.BubbleMetadata m26539b(Notification notification) {
            return notification.getBubbleMetadata();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m26540c(android.app.RemoteInput remoteInput) {
            return remoteInput.getEditChoicesBeforeSending();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static LocusId m26541d(Notification notification) {
            return notification.getLocusId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static boolean m26542e(Notification.Action action) {
            return action.isContextual();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26543a(Notification.Action action) {
            return action.isAuthenticationRequired();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface BadgeIconType {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class BigPictureStyle extends Style {

        /* JADX INFO: renamed from: e */
        private IconCompat f35193e;

        /* JADX INFO: renamed from: f */
        private IconCompat f35194f;

        /* JADX INFO: renamed from: g */
        private boolean f35195g;

        /* JADX INFO: renamed from: h */
        private CharSequence f35196h;

        /* JADX INFO: renamed from: i */
        private boolean f35197i;

        @RequiresApi
        private static class Api23Impl {
            @RequiresApi
            /* JADX INFO: renamed from: a */
            static void m26548a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @RequiresApi
        private static class Api31Impl {
            @RequiresApi
            /* JADX INFO: renamed from: a */
            static void m26549a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            @RequiresApi
            /* JADX INFO: renamed from: b */
            static void m26550b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            @RequiresApi
            /* JADX INFO: renamed from: c */
            static void m26551c(Notification.BigPictureStyle bigPictureStyle, boolean z2) {
                bigPictureStyle.showBigPictureWhenCollapsed(z2);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(notificationBuilderWithBuilderAccessor.mo26462a()).setBigContentTitle(this.f35286b);
            IconCompat iconCompat = this.f35193e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    Api31Impl.m26549a(bigContentTitle, this.f35193e.m27238z(notificationBuilderWithBuilderAccessor instanceof NotificationCompatBuilder ? ((NotificationCompatBuilder) notificationBuilderWithBuilderAccessor).m26720f() : null));
                } else if (iconCompat.m27230q() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f35193e.m27227m());
                }
            }
            if (this.f35195g) {
                IconCompat iconCompat2 = this.f35194f;
                if (iconCompat2 == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else if (Build.VERSION.SDK_INT >= 23) {
                    Api23Impl.m26548a(bigContentTitle, this.f35194f.m27238z(notificationBuilderWithBuilderAccessor instanceof NotificationCompatBuilder ? ((NotificationCompatBuilder) notificationBuilderWithBuilderAccessor).m26720f() : null));
                } else if (iconCompat2.m27230q() == 1) {
                    bigContentTitle.bigLargeIcon(this.f35194f.m27227m());
                } else {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                }
            }
            if (this.f35288d) {
                bigContentTitle.setSummaryText(this.f35287c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                Api31Impl.m26551c(bigContentTitle, this.f35197i);
                Api31Impl.m26550b(bigContentTitle, this.f35196h);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: k */
        protected String mo26545k() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        /* JADX INFO: renamed from: q */
        public BigPictureStyle m26546q(Bitmap bitmap) {
            this.f35194f = bitmap == null ? null : IconCompat.m27219h(bitmap);
            this.f35195g = true;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public BigPictureStyle m26547r(Bitmap bitmap) {
            this.f35193e = bitmap == null ? null : IconCompat.m27219h(bitmap);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class BigTextStyle extends Style {

        /* JADX INFO: renamed from: e */
        private CharSequence f35198e;

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: a */
        public void mo26552a(Bundle bundle) {
            super.mo26552a(bundle);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.mo26462a()).setBigContentTitle(this.f35286b).bigText(this.f35198e);
            if (this.f35288d) {
                bigTextStyleBigText.setSummaryText(this.f35287c);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: k */
        protected String mo26545k() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        /* JADX INFO: renamed from: q */
        public BigTextStyle m26553q(CharSequence charSequence) {
            this.f35198e = Builder.m26576j(charSequence);
            return this;
        }
    }

    public static final class BubbleMetadata {

        /* JADX INFO: renamed from: a */
        private PendingIntent f35199a;

        /* JADX INFO: renamed from: b */
        private PendingIntent f35200b;

        /* JADX INFO: renamed from: c */
        private IconCompat f35201c;

        /* JADX INFO: renamed from: d */
        private int f35202d;

        /* JADX INFO: renamed from: e */
        private int f35203e;

        /* JADX INFO: renamed from: f */
        private int f35204f;

        /* JADX INFO: renamed from: g */
        private String f35205g;

        /* JADX INFO: loaded from: classes8.dex */
        @RequiresApi
        private static class Api29Impl {
            @Nullable
            @RequiresApi
            /* JADX INFO: renamed from: a */
            static BubbleMetadata m26565a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
                    return null;
                }
                Builder builderM26575g = new Builder(bubbleMetadata.getIntent(), IconCompat.m27214c(bubbleMetadata.getIcon())).m26571b(bubbleMetadata.getAutoExpandBubble()).m26572c(bubbleMetadata.getDeleteIntent()).m26575g(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    builderM26575g.m26573d(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    builderM26575g.m26574e(bubbleMetadata.getDesiredHeightResId());
                }
                return builderM26575g.m26570a();
            }

            @Nullable
            @RequiresApi
            /* JADX INFO: renamed from: b */
            static Notification.BubbleMetadata m26566b(@Nullable BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.m26561g() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(bubbleMetadata.m26560f().m27237y()).setIntent(bubbleMetadata.m26561g()).setDeleteIntent(bubbleMetadata.m26557c()).setAutoExpandBubble(bubbleMetadata.m26556b()).setSuppressNotification(bubbleMetadata.m26563i());
                if (bubbleMetadata.m26558d() != 0) {
                    suppressNotification.setDesiredHeight(bubbleMetadata.m26558d());
                }
                if (bubbleMetadata.m26559e() != 0) {
                    suppressNotification.setDesiredHeightResId(bubbleMetadata.m26559e());
                }
                return suppressNotification.build();
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @RequiresApi
        private static class Api30Impl {
            @Nullable
            @RequiresApi
            /* JADX INFO: renamed from: a */
            static BubbleMetadata m26567a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null) {
                    return null;
                }
                Builder builder = bubbleMetadata.getShortcutId() != null ? new Builder(bubbleMetadata.getShortcutId()) : new Builder(bubbleMetadata.getIntent(), IconCompat.m27214c(bubbleMetadata.getIcon()));
                builder.m26571b(bubbleMetadata.getAutoExpandBubble()).m26572c(bubbleMetadata.getDeleteIntent()).m26575g(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    builder.m26573d(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    builder.m26574e(bubbleMetadata.getDesiredHeightResId());
                }
                return builder.m26570a();
            }

            @Nullable
            @RequiresApi
            /* JADX INFO: renamed from: b */
            static Notification.BubbleMetadata m26568b(@Nullable BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder builder = bubbleMetadata.m26562h() != null ? new Notification.BubbleMetadata.Builder(bubbleMetadata.m26562h()) : new Notification.BubbleMetadata.Builder(bubbleMetadata.m26561g(), bubbleMetadata.m26560f().m27237y());
                builder.setDeleteIntent(bubbleMetadata.m26557c()).setAutoExpandBubble(bubbleMetadata.m26556b()).setSuppressNotification(bubbleMetadata.m26563i());
                if (bubbleMetadata.m26558d() != 0) {
                    builder.setDesiredHeight(bubbleMetadata.m26558d());
                }
                if (bubbleMetadata.m26559e() != 0) {
                    builder.setDesiredHeightResId(bubbleMetadata.m26559e());
                }
                return builder.build();
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private PendingIntent f35206a;

            /* JADX INFO: renamed from: b */
            private IconCompat f35207b;

            /* JADX INFO: renamed from: c */
            private int f35208c;

            /* JADX INFO: renamed from: d */
            private int f35209d;

            /* JADX INFO: renamed from: e */
            private int f35210e;

            /* JADX INFO: renamed from: f */
            private PendingIntent f35211f;

            /* JADX INFO: renamed from: g */
            private String f35212g;

            public Builder(PendingIntent pendingIntent, IconCompat iconCompat) {
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
                if (iconCompat == null) {
                    throw new NullPointerException("Bubbles require non-null icon");
                }
                this.f35206a = pendingIntent;
                this.f35207b = iconCompat;
            }

            public Builder(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new NullPointerException("Bubble requires a non-null shortcut id");
                }
                this.f35212g = str;
            }

            /* JADX INFO: renamed from: f */
            private Builder m26569f(int i3, boolean z2) {
                if (z2) {
                    this.f35210e = i3 | this.f35210e;
                } else {
                    this.f35210e = (~i3) & this.f35210e;
                }
                return this;
            }

            /* JADX INFO: renamed from: a */
            public BubbleMetadata m26570a() {
                String str = this.f35212g;
                if (str == null && this.f35206a == null) {
                    throw new NullPointerException("Must supply pending intent or shortcut to bubble");
                }
                if (str == null && this.f35207b == null) {
                    throw new NullPointerException("Must supply an icon or shortcut for the bubble");
                }
                BubbleMetadata bubbleMetadata = new BubbleMetadata(this.f35206a, this.f35211f, this.f35207b, this.f35208c, this.f35209d, this.f35210e, str);
                bubbleMetadata.m26564j(this.f35210e);
                return bubbleMetadata;
            }

            /* JADX INFO: renamed from: b */
            public Builder m26571b(boolean z2) {
                m26569f(1, z2);
                return this;
            }

            /* JADX INFO: renamed from: c */
            public Builder m26572c(PendingIntent pendingIntent) {
                this.f35211f = pendingIntent;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public Builder m26573d(int i3) {
                this.f35208c = Math.max(i3, 0);
                this.f35209d = 0;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public Builder m26574e(int i3) {
                this.f35209d = i3;
                this.f35208c = 0;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public Builder m26575g(boolean z2) {
                m26569f(2, z2);
                return this;
            }
        }

        private BubbleMetadata(PendingIntent pendingIntent, PendingIntent pendingIntent2, IconCompat iconCompat, int i3, int i4, int i5, String str) {
            this.f35199a = pendingIntent;
            this.f35201c = iconCompat;
            this.f35202d = i3;
            this.f35203e = i4;
            this.f35200b = pendingIntent2;
            this.f35204f = i5;
            this.f35205g = str;
        }

        /* JADX INFO: renamed from: a */
        public static BubbleMetadata m26554a(Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                return Api30Impl.m26567a(bubbleMetadata);
            }
            if (i3 == 29) {
                return Api29Impl.m26565a(bubbleMetadata);
            }
            return null;
        }

        /* JADX INFO: renamed from: k */
        public static Notification.BubbleMetadata m26555k(BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                return Api30Impl.m26568b(bubbleMetadata);
            }
            if (i3 == 29) {
                return Api29Impl.m26566b(bubbleMetadata);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public boolean m26556b() {
            return (this.f35204f & 1) != 0;
        }

        /* JADX INFO: renamed from: c */
        public PendingIntent m26557c() {
            return this.f35200b;
        }

        /* JADX INFO: renamed from: d */
        public int m26558d() {
            return this.f35202d;
        }

        /* JADX INFO: renamed from: e */
        public int m26559e() {
            return this.f35203e;
        }

        /* JADX INFO: renamed from: f */
        public IconCompat m26560f() {
            return this.f35201c;
        }

        /* JADX INFO: renamed from: g */
        public PendingIntent m26561g() {
            return this.f35199a;
        }

        /* JADX INFO: renamed from: h */
        public String m26562h() {
            return this.f35205g;
        }

        /* JADX INFO: renamed from: i */
        public boolean m26563i() {
            return (this.f35204f & 2) != 0;
        }

        /* JADX INFO: renamed from: j */
        public void m26564j(int i3) {
            this.f35204f = i3;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder {

        /* JADX INFO: renamed from: A */
        boolean f35213A;

        /* JADX INFO: renamed from: B */
        boolean f35214B;

        /* JADX INFO: renamed from: C */
        boolean f35215C;

        /* JADX INFO: renamed from: D */
        String f35216D;

        /* JADX INFO: renamed from: E */
        Bundle f35217E;

        /* JADX INFO: renamed from: F */
        int f35218F;

        /* JADX INFO: renamed from: G */
        int f35219G;

        /* JADX INFO: renamed from: H */
        Notification f35220H;

        /* JADX INFO: renamed from: I */
        RemoteViews f35221I;

        /* JADX INFO: renamed from: J */
        RemoteViews f35222J;

        /* JADX INFO: renamed from: K */
        RemoteViews f35223K;

        /* JADX INFO: renamed from: L */
        String f35224L;

        /* JADX INFO: renamed from: M */
        int f35225M;

        /* JADX INFO: renamed from: N */
        String f35226N;

        /* JADX INFO: renamed from: O */
        LocusIdCompat f35227O;

        /* JADX INFO: renamed from: P */
        long f35228P;

        /* JADX INFO: renamed from: Q */
        int f35229Q;

        /* JADX INFO: renamed from: R */
        int f35230R;

        /* JADX INFO: renamed from: S */
        boolean f35231S;

        /* JADX INFO: renamed from: T */
        BubbleMetadata f35232T;

        /* JADX INFO: renamed from: U */
        Notification f35233U;

        /* JADX INFO: renamed from: V */
        boolean f35234V;

        /* JADX INFO: renamed from: W */
        Object f35235W;

        /* JADX INFO: renamed from: X */
        public ArrayList f35236X;

        /* JADX INFO: renamed from: a */
        public Context f35237a;

        /* JADX INFO: renamed from: b */
        public ArrayList f35238b;

        /* JADX INFO: renamed from: c */
        public ArrayList f35239c;

        /* JADX INFO: renamed from: d */
        ArrayList f35240d;

        /* JADX INFO: renamed from: e */
        CharSequence f35241e;

        /* JADX INFO: renamed from: f */
        CharSequence f35242f;

        /* JADX INFO: renamed from: g */
        PendingIntent f35243g;

        /* JADX INFO: renamed from: h */
        PendingIntent f35244h;

        /* JADX INFO: renamed from: i */
        RemoteViews f35245i;

        /* JADX INFO: renamed from: j */
        IconCompat f35246j;

        /* JADX INFO: renamed from: k */
        CharSequence f35247k;

        /* JADX INFO: renamed from: l */
        int f35248l;

        /* JADX INFO: renamed from: m */
        int f35249m;

        /* JADX INFO: renamed from: n */
        boolean f35250n;

        /* JADX INFO: renamed from: o */
        boolean f35251o;

        /* JADX INFO: renamed from: p */
        boolean f35252p;

        /* JADX INFO: renamed from: q */
        Style f35253q;

        /* JADX INFO: renamed from: r */
        CharSequence f35254r;

        /* JADX INFO: renamed from: s */
        CharSequence f35255s;

        /* JADX INFO: renamed from: t */
        CharSequence[] f35256t;

        /* JADX INFO: renamed from: u */
        int f35257u;

        /* JADX INFO: renamed from: v */
        int f35258v;

        /* JADX INFO: renamed from: w */
        boolean f35259w;

        /* JADX INFO: renamed from: x */
        String f35260x;

        /* JADX INFO: renamed from: y */
        boolean f35261y;

        /* JADX INFO: renamed from: z */
        String f35262z;

        @RequiresApi
        static class Api21Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static AudioAttributes m26612a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static AudioAttributes.Builder m26613b() {
                return new AudioAttributes.Builder();
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static AudioAttributes.Builder m26614c(AudioAttributes.Builder builder, int i3) {
                return builder.setContentType(i3);
            }

            @DoNotInline
            /* JADX INFO: renamed from: d */
            static AudioAttributes.Builder m26615d(AudioAttributes.Builder builder, int i3) {
                return builder.setLegacyStreamType(i3);
            }

            @DoNotInline
            /* JADX INFO: renamed from: e */
            static AudioAttributes.Builder m26616e(AudioAttributes.Builder builder, int i3) {
                return builder.setUsage(i3);
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @RequiresApi
        static class Api23Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Icon m26617a(Notification notification) {
                return notification.getLargeIcon();
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Icon m26618b(Notification notification) {
                return notification.getSmallIcon();
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @RequiresApi
        static class Api24Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static RemoteViews m26619a(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static RemoteViews m26620b(Notification.Builder builder) {
                return builder.createContentView();
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static RemoteViews m26621c(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            @DoNotInline
            /* JADX INFO: renamed from: d */
            static Notification.Builder m26622d(Context context, Notification notification) {
                return Notification.Builder.recoverBuilder(context, notification);
            }
        }

        public Builder(Context context) {
            this(context, null);
        }

        public Builder(Context context, String str) {
            this.f35238b = new ArrayList();
            this.f35239c = new ArrayList();
            this.f35240d = new ArrayList();
            this.f35250n = true;
            this.f35213A = false;
            this.f35218F = 0;
            this.f35219G = 0;
            this.f35225M = 0;
            this.f35229Q = 0;
            this.f35230R = 0;
            Notification notification = new Notification();
            this.f35233U = notification;
            this.f35237a = context;
            this.f35224L = str;
            notification.when = System.currentTimeMillis();
            this.f35233U.audioStreamType = -1;
            this.f35249m = 0;
            this.f35236X = new ArrayList();
            this.f35231S = true;
        }

        /* JADX INFO: renamed from: j */
        protected static CharSequence m26576j(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* JADX INFO: renamed from: s */
        private void m26577s(int i3, boolean z2) {
            if (z2) {
                Notification notification = this.f35233U;
                notification.flags = i3 | notification.flags;
            } else {
                Notification notification2 = this.f35233U;
                notification2.flags = (~i3) & notification2.flags;
            }
        }

        /* JADX INFO: renamed from: A */
        public Builder m26578A(int i3, int i4, boolean z2) {
            this.f35257u = i3;
            this.f35258v = i4;
            this.f35259w = z2;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public Builder m26579B(boolean z2) {
            this.f35250n = z2;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public Builder m26580C(int i3) {
            this.f35233U.icon = i3;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public Builder m26581D(Uri uri) {
            Notification notification = this.f35233U;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderM26616e = Api21Impl.m26616e(Api21Impl.m26614c(Api21Impl.m26613b(), 4), 5);
            this.f35233U.audioAttributes = Api21Impl.m26612a(builderM26616e);
            return this;
        }

        /* JADX INFO: renamed from: E */
        public Builder m26582E(Style style) {
            if (this.f35253q != style) {
                this.f35253q = style;
                if (style != null) {
                    style.m26703p(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: F */
        public Builder m26583F(CharSequence charSequence) {
            this.f35254r = m26576j(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: G */
        public Builder m26584G(CharSequence charSequence) {
            this.f35233U.tickerText = m26576j(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: H */
        public Builder m26585H(long[] jArr) {
            this.f35233U.vibrate = jArr;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public Builder m26586I(int i3) {
            this.f35219G = i3;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public Builder m26587J(long j3) {
            this.f35233U.when = j3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public Builder m26588a(int i3, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f35238b.add(new Action(i3, charSequence, pendingIntent));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Notification m26589b() {
            return new NotificationCompatBuilder(this).m26718c();
        }

        /* JADX INFO: renamed from: c */
        public RemoteViews m26590c() {
            return this.f35222J;
        }

        /* JADX INFO: renamed from: d */
        public int m26591d() {
            return this.f35218F;
        }

        /* JADX INFO: renamed from: e */
        public RemoteViews m26592e() {
            return this.f35221I;
        }

        /* JADX INFO: renamed from: f */
        public Bundle m26593f() {
            if (this.f35217E == null) {
                this.f35217E = new Bundle();
            }
            return this.f35217E;
        }

        /* JADX INFO: renamed from: g */
        public RemoteViews m26594g() {
            return this.f35223K;
        }

        /* JADX INFO: renamed from: h */
        public int m26595h() {
            return this.f35249m;
        }

        /* JADX INFO: renamed from: i */
        public long m26596i() {
            if (this.f35250n) {
                return this.f35233U.when;
            }
            return 0L;
        }

        /* JADX INFO: renamed from: k */
        public Builder m26597k(boolean z2) {
            m26577s(16, z2);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m26598l(String str) {
            this.f35224L = str;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m26599m(int i3) {
            this.f35218F = i3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m26600n(PendingIntent pendingIntent) {
            this.f35243g = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m26601o(CharSequence charSequence) {
            this.f35242f = m26576j(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Builder m26602p(CharSequence charSequence) {
            this.f35241e = m26576j(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m26603q(int i3) {
            Notification notification = this.f35233U;
            notification.defaults = i3;
            if ((i3 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m26604r(PendingIntent pendingIntent) {
            this.f35233U.deleteIntent = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public Builder m26605t(int i3) {
            this.f35230R = i3;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public Builder m26606u(Bitmap bitmap) {
            this.f35246j = bitmap == null ? null : IconCompat.m27219h(NotificationCompat.reduceLargeIconSize(this.f35237a, bitmap));
            return this;
        }

        /* JADX INFO: renamed from: v */
        public Builder m26607v(int i3, int i4, int i5) {
            Notification notification = this.f35233U;
            notification.ledARGB = i3;
            notification.ledOnMS = i4;
            notification.ledOffMS = i5;
            notification.flags = ((i4 == 0 || i5 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        /* JADX INFO: renamed from: w */
        public Builder m26608w(boolean z2) {
            this.f35213A = z2;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public Builder m26609x(int i3) {
            this.f35248l = i3;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public Builder m26610y(boolean z2) {
            m26577s(2, z2);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public Builder m26611z(int i3) {
            this.f35249m = i3;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class CallStyle extends Style {

        /* JADX INFO: renamed from: e */
        private int f35263e;

        /* JADX INFO: renamed from: f */
        private Person f35264f;

        /* JADX INFO: renamed from: g */
        private PendingIntent f35265g;

        /* JADX INFO: renamed from: h */
        private PendingIntent f35266h;

        /* JADX INFO: renamed from: i */
        private PendingIntent f35267i;

        /* JADX INFO: renamed from: j */
        private boolean f35268j;

        /* JADX INFO: renamed from: k */
        private Integer f35269k;

        /* JADX INFO: renamed from: l */
        private Integer f35270l;

        /* JADX INFO: renamed from: m */
        private IconCompat f35271m;

        /* JADX INFO: renamed from: n */
        private CharSequence f35272n;

        /* JADX INFO: loaded from: classes3.dex */
        @RequiresApi
        static class Api20Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Action.Builder m26629a(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Notification.Action.Builder m26630b(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static Notification.Action m26631c(Notification.Action.Builder builder) {
                return builder.build();
            }

            @DoNotInline
            /* JADX INFO: renamed from: d */
            static Notification.Action.Builder m26632d(int i3, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i3, charSequence, pendingIntent);
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @RequiresApi
        static class Api21Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Builder m26633a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Notification.Builder m26634b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @RequiresApi
        static class Api23Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Parcelable m26635a(Icon icon) {
                return icon;
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Notification.Action.Builder m26636b(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static void m26637c(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @RequiresApi
        static class Api24Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Action.Builder m26638a(Notification.Action.Builder builder, boolean z2) {
                return builder.setAllowGeneratedReplies(z2);
            }
        }

        @RequiresApi
        static class Api28Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Builder m26639a(Notification.Builder builder, android.app.Person person) {
                return builder.addPerson(person);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Parcelable m26640b(android.app.Person person) {
                return person;
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @RequiresApi
        static class Api31Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.CallStyle m26641a(@NonNull android.app.Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Notification.CallStyle m26642b(@NonNull android.app.Person person, @NonNull PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static Notification.CallStyle m26643c(@NonNull android.app.Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            @DoNotInline
            /* JADX INFO: renamed from: d */
            static Notification.CallStyle m26644d(Notification.CallStyle callStyle, @ColorInt int i3) {
                return callStyle.setAnswerButtonColorHint(i3);
            }

            @DoNotInline
            /* JADX INFO: renamed from: e */
            static Notification.Action.Builder m26645e(Notification.Action.Builder builder, boolean z2) {
                return builder.setAuthenticationRequired(z2);
            }

            @DoNotInline
            /* JADX INFO: renamed from: f */
            static Notification.CallStyle m26646f(Notification.CallStyle callStyle, @ColorInt int i3) {
                return callStyle.setDeclineButtonColorHint(i3);
            }

            @DoNotInline
            /* JADX INFO: renamed from: g */
            static Notification.CallStyle m26647g(Notification.CallStyle callStyle, boolean z2) {
                return callStyle.setIsVideo(z2);
            }

            @DoNotInline
            /* JADX INFO: renamed from: h */
            static Notification.CallStyle m26648h(Notification.CallStyle callStyle, @Nullable Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            @DoNotInline
            /* JADX INFO: renamed from: i */
            static Notification.CallStyle m26649i(Notification.CallStyle callStyle, @Nullable CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface CallType {
        }

        /* JADX INFO: renamed from: r */
        private String m26623r() {
            int i3 = this.f35263e;
            if (i3 == 1) {
                return this.f35285a.f35237a.getResources().getString(R.string.f35041e);
            }
            if (i3 == 2) {
                return this.f35285a.f35237a.getResources().getString(R.string.f35042f);
            }
            if (i3 != 3) {
                return null;
            }
            return this.f35285a.f35237a.getResources().getString(R.string.f35043g);
        }

        /* JADX INFO: renamed from: s */
        private boolean m26624s(Action action) {
            return action != null && action.m26501c().getBoolean("key_action_priority");
        }

        /* JADX INFO: renamed from: t */
        private Action m26625t(int i3, int i4, Integer num, int i5, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(ContextCompat.getColor(this.f35285a.f35237a, i5));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f35285a.f35237a.getResources().getString(i4));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            Action actionM26511a = new Action.Builder(IconCompat.m27222k(this.f35285a.f35237a, i3), spannableStringBuilder, pendingIntent).m26511a();
            actionM26511a.m26501c().putBoolean("key_action_priority", true);
            return actionM26511a;
        }

        /* JADX INFO: renamed from: u */
        private Action m26626u() {
            int i3 = R.drawable.f34967b;
            int i4 = R.drawable.f34966a;
            PendingIntent pendingIntent = this.f35265g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z2 = this.f35268j;
            return m26625t(z2 ? i3 : i4, z2 ? R.string.f35038b : R.string.f35037a, this.f35269k, R.color.f34953a, pendingIntent);
        }

        /* JADX INFO: renamed from: v */
        private Action m26627v() {
            int i3 = R.drawable.f34968c;
            PendingIntent pendingIntent = this.f35266h;
            return pendingIntent == null ? m26625t(i3, R.string.f35040d, this.f35270l, R.color.f34954b, this.f35267i) : m26625t(i3, R.string.f35039c, this.f35270l, R.color.f34954b, pendingIntent);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: a */
        public void mo26552a(Bundle bundle) {
            super.mo26552a(bundle);
            bundle.putInt(NotificationCompat.EXTRA_CALL_TYPE, this.f35263e);
            bundle.putBoolean(NotificationCompat.EXTRA_CALL_IS_VIDEO, this.f35268j);
            Person person = this.f35264f;
            if (person != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable(NotificationCompat.EXTRA_CALL_PERSON, Api28Impl.m26640b(person.m26815i()));
                } else {
                    bundle.putParcelable(NotificationCompat.EXTRA_CALL_PERSON_COMPAT, person.m26816j());
                }
            }
            IconCompat iconCompat = this.f35271m;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    bundle.putParcelable(NotificationCompat.EXTRA_VERIFICATION_ICON, Api23Impl.m26635a(iconCompat.m27238z(this.f35285a.f35237a)));
                } else {
                    bundle.putParcelable(NotificationCompat.EXTRA_VERIFICATION_ICON_COMPAT, iconCompat.m27236x());
                }
            }
            bundle.putCharSequence(NotificationCompat.EXTRA_VERIFICATION_TEXT, this.f35272n);
            bundle.putParcelable(NotificationCompat.EXTRA_ANSWER_INTENT, this.f35265g);
            bundle.putParcelable(NotificationCompat.EXTRA_DECLINE_INTENT, this.f35266h);
            bundle.putParcelable(NotificationCompat.EXTRA_HANG_UP_INTENT, this.f35267i);
            Integer num = this.f35269k;
            if (num != null) {
                bundle.putInt(NotificationCompat.EXTRA_ANSWER_COLOR, num.intValue());
            }
            Integer num2 = this.f35270l;
            if (num2 != null) {
                bundle.putInt(NotificationCompat.EXTRA_DECLINE_COLOR, num2.intValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            int i3 = Build.VERSION.SDK_INT;
            CharSequence charSequenceM26623r = null;
            callStyleM26641a = null;
            Notification.CallStyle callStyleM26641a = null;
            charSequenceM26623r = null;
            if (i3 < 31) {
                Notification.Builder builderMo26462a = notificationBuilderWithBuilderAccessor.mo26462a();
                Person person = this.f35264f;
                builderMo26462a.setContentTitle(person != null ? person.m26810d() : null);
                Bundle bundle = this.f35285a.f35217E;
                if (bundle != null && bundle.containsKey(NotificationCompat.EXTRA_TEXT)) {
                    charSequenceM26623r = this.f35285a.f35217E.getCharSequence(NotificationCompat.EXTRA_TEXT);
                }
                if (charSequenceM26623r == null) {
                    charSequenceM26623r = m26623r();
                }
                builderMo26462a.setContentText(charSequenceM26623r);
                Person person2 = this.f35264f;
                if (person2 != null) {
                    if (i3 >= 23 && person2.m26808b() != null) {
                        Api23Impl.m26637c(builderMo26462a, this.f35264f.m26808b().m27238z(this.f35285a.f35237a));
                    }
                    if (i3 >= 28) {
                        Api28Impl.m26639a(builderMo26462a, this.f35264f.m26815i());
                    } else {
                        Api21Impl.m26633a(builderMo26462a, this.f35264f.m26811e());
                    }
                }
                Api21Impl.m26634b(builderMo26462a, NotificationCompat.CATEGORY_CALL);
                return;
            }
            int i4 = this.f35263e;
            if (i4 == 1) {
                callStyleM26641a = Api31Impl.m26641a(this.f35264f.m26815i(), this.f35266h, this.f35265g);
            } else if (i4 == 2) {
                callStyleM26641a = Api31Impl.m26642b(this.f35264f.m26815i(), this.f35267i);
            } else if (i4 == 3) {
                callStyleM26641a = Api31Impl.m26643c(this.f35264f.m26815i(), this.f35267i, this.f35265g);
            } else if (Log.isLoggable(NotificationCompat.TAG, 3)) {
                Log.d(NotificationCompat.TAG, "Unrecognized call type in CallStyle: " + String.valueOf(this.f35263e));
            }
            if (callStyleM26641a != null) {
                callStyleM26641a.setBuilder(notificationBuilderWithBuilderAccessor.mo26462a());
                Integer num = this.f35269k;
                if (num != null) {
                    Api31Impl.m26644d(callStyleM26641a, num.intValue());
                }
                Integer num2 = this.f35270l;
                if (num2 != null) {
                    Api31Impl.m26646f(callStyleM26641a, num2.intValue());
                }
                Api31Impl.m26649i(callStyleM26641a, this.f35272n);
                IconCompat iconCompat = this.f35271m;
                if (iconCompat != null) {
                    Api31Impl.m26648h(callStyleM26641a, iconCompat.m27238z(this.f35285a.f35237a));
                }
                Api31Impl.m26647g(callStyleM26641a, this.f35268j);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: k */
        protected String mo26545k() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        /* JADX INFO: renamed from: q */
        public ArrayList m26628q() {
            Action actionM26627v = m26627v();
            Action actionM26626u = m26626u();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(actionM26627v);
            ArrayList<Action> arrayList2 = this.f35285a.f35238b;
            int i3 = 2;
            if (arrayList2 != null) {
                for (Action action : arrayList2) {
                    if (action.m26509k()) {
                        arrayList.add(action);
                    } else if (!m26624s(action) && i3 > 1) {
                        arrayList.add(action);
                        i3--;
                    }
                    if (actionM26626u != null && i3 == 1) {
                        arrayList.add(actionM26626u);
                        i3--;
                    }
                }
            }
            if (actionM26626u != null && i3 >= 1) {
                arrayList.add(actionM26626u);
            }
            return arrayList;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class CarExtender implements Extender {

        /* JADX INFO: loaded from: classes7.dex */
        @RequiresApi
        static class Api20Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static android.app.RemoteInput.Builder m26650a(android.app.RemoteInput.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static android.app.RemoteInput m26651b(android.app.RemoteInput.Builder builder) {
                return builder.build();
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static Parcelable m26652c(android.app.RemoteInput remoteInput) {
                return remoteInput;
            }

            @DoNotInline
            /* JADX INFO: renamed from: d */
            static android.app.RemoteInput.Builder m26653d(String str) {
                return new android.app.RemoteInput.Builder(str);
            }

            @DoNotInline
            /* JADX INFO: renamed from: e */
            static boolean m26654e(android.app.RemoteInput remoteInput) {
                return remoteInput.getAllowFreeFormInput();
            }

            @DoNotInline
            /* JADX INFO: renamed from: f */
            static CharSequence[] m26655f(android.app.RemoteInput remoteInput) {
                return remoteInput.getChoices();
            }

            @DoNotInline
            /* JADX INFO: renamed from: g */
            static Bundle m26656g(android.app.RemoteInput remoteInput) {
                return remoteInput.getExtras();
            }

            @DoNotInline
            /* JADX INFO: renamed from: h */
            static CharSequence m26657h(android.app.RemoteInput remoteInput) {
                return remoteInput.getLabel();
            }

            @DoNotInline
            /* JADX INFO: renamed from: i */
            static String m26658i(android.app.RemoteInput remoteInput) {
                return remoteInput.getResultKey();
            }

            @DoNotInline
            /* JADX INFO: renamed from: j */
            static android.app.RemoteInput.Builder m26659j(android.app.RemoteInput.Builder builder, boolean z2) {
                return builder.setAllowFreeFormInput(z2);
            }

            @DoNotInline
            /* JADX INFO: renamed from: k */
            static android.app.RemoteInput.Builder m26660k(android.app.RemoteInput.Builder builder, CharSequence[] charSequenceArr) {
                return builder.setChoices(charSequenceArr);
            }

            @DoNotInline
            /* JADX INFO: renamed from: l */
            static android.app.RemoteInput.Builder m26661l(android.app.RemoteInput.Builder builder, CharSequence charSequence) {
                return builder.setLabel(charSequence);
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @RequiresApi
        static class Api29Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static int m26662a(android.app.RemoteInput remoteInput) {
                return remoteInput.getEditChoicesBeforeSending();
            }
        }

        @Deprecated
        public static class UnreadConversation {

            public static class Builder {
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class DecoratedCustomViewStyle extends Style {

        /* JADX INFO: loaded from: classes4.dex */
        @RequiresApi
        static class Api24Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Style m26669a() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        /* JADX INFO: renamed from: q */
        private RemoteViews m26663q(RemoteViews remoteViews, boolean z2) {
            int iMin;
            int i3 = 0;
            RemoteViews remoteViewsM26700c = m26700c(true, R.layout.f35036c, false);
            remoteViewsM26700c.removeAllViews(R.id.f34981L);
            List listM26665s = m26665s(this.f35285a.f35238b);
            if (!z2 || listM26665s == null || (iMin = Math.min(listM26665s.size(), 3)) <= 0) {
                i3 = 8;
            } else {
                for (int i4 = 0; i4 < iMin; i4++) {
                    remoteViewsM26700c.addView(R.id.f34981L, m26664r((Action) listM26665s.get(i4)));
                }
            }
            remoteViewsM26700c.setViewVisibility(R.id.f34981L, i3);
            remoteViewsM26700c.setViewVisibility(R.id.f34978I, i3);
            m26701d(remoteViewsM26700c, remoteViews);
            return remoteViewsM26700c;
        }

        /* JADX INFO: renamed from: r */
        private RemoteViews m26664r(Action action) {
            boolean z2 = action.f35177k == null;
            RemoteViews remoteViews = new RemoteViews(this.f35285a.f35237a.getPackageName(), z2 ? R.layout.f35035b : R.layout.f35034a);
            IconCompat iconCompatM26503e = action.m26503e();
            if (iconCompatM26503e != null) {
                remoteViews.setImageViewBitmap(R.id.f34979J, m26702h(iconCompatM26503e, R.color.f34955c));
            }
            remoteViews.setTextViewText(R.id.f34980K, action.f35176j);
            if (!z2) {
                remoteViews.setOnClickPendingIntent(R.id.f34977H, action.f35177k);
            }
            remoteViews.setContentDescription(R.id.f34977H, action.f35176j);
            return remoteViews;
        }

        /* JADX INFO: renamed from: s */
        private static List m26665s(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Action action = (Action) it.next();
                if (!action.m26509k()) {
                    arrayList.add(action);
                }
            }
            return arrayList;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                notificationBuilderWithBuilderAccessor.mo26462a().setStyle(Api24Impl.m26669a());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: k */
        protected String mo26545k() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: m */
        public RemoteViews mo26666m(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsM26590c = this.f35285a.m26590c();
            if (remoteViewsM26590c == null) {
                remoteViewsM26590c = this.f35285a.m26592e();
            }
            if (remoteViewsM26590c == null) {
                return null;
            }
            return m26663q(remoteViewsM26590c, true);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: n */
        public RemoteViews mo26667n(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT < 24 && this.f35285a.m26592e() != null) {
                return m26663q(this.f35285a.m26592e(), false);
            }
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: o */
        public RemoteViews mo26668o(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsM26594g = this.f35285a.m26594g();
            RemoteViews remoteViewsM26592e = remoteViewsM26594g != null ? remoteViewsM26594g : this.f35285a.m26592e();
            if (remoteViewsM26594g == null) {
                return null;
            }
            return m26663q(remoteViewsM26592e, true);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface Extender {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GroupAlertBehavior {
    }

    public static class InboxStyle extends Style {

        /* JADX INFO: renamed from: e */
        private ArrayList f35273e;

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(notificationBuilderWithBuilderAccessor.mo26462a()).setBigContentTitle(this.f35286b);
            if (this.f35288d) {
                bigContentTitle.setSummaryText(this.f35287c);
            }
            Iterator it = this.f35273e.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine((CharSequence) it.next());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: k */
        protected String mo26545k() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class MessagingStyle extends Style {

        /* JADX INFO: renamed from: e */
        private final List f35274e;

        /* JADX INFO: renamed from: f */
        private final List f35275f;

        /* JADX INFO: renamed from: g */
        private Person f35276g;

        /* JADX INFO: renamed from: h */
        private CharSequence f35277h;

        /* JADX INFO: renamed from: i */
        private Boolean f35278i;

        /* JADX INFO: loaded from: classes4.dex */
        @RequiresApi
        static class Api24Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.MessagingStyle m26676a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Notification.MessagingStyle m26677b(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static Notification.MessagingStyle m26678c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @RequiresApi
        static class Api26Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.MessagingStyle m26679a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        @RequiresApi
        static class Api28Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.MessagingStyle m26680a(android.app.Person person) {
                return new Notification.MessagingStyle(person);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Notification.MessagingStyle m26681b(Notification.MessagingStyle messagingStyle, boolean z2) {
                return messagingStyle.setGroupConversation(z2);
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        public static final class Message {

            /* JADX INFO: renamed from: a */
            private final CharSequence f35279a;

            /* JADX INFO: renamed from: b */
            private final long f35280b;

            /* JADX INFO: renamed from: c */
            private final Person f35281c;

            /* JADX INFO: renamed from: d */
            private Bundle f35282d;

            /* JADX INFO: renamed from: e */
            private String f35283e;

            /* JADX INFO: renamed from: f */
            private Uri f35284f;

            /* JADX INFO: loaded from: classes10.dex */
            @RequiresApi
            static class Api24Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static Notification.MessagingStyle.Message m26690a(CharSequence charSequence, long j3, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j3, charSequence2);
                }

                @DoNotInline
                /* JADX INFO: renamed from: b */
                static Notification.MessagingStyle.Message m26691b(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            @RequiresApi
            static class Api28Impl {
                @DoNotInline
                /* JADX INFO: renamed from: a */
                static Parcelable m26692a(android.app.Person person) {
                    return person;
                }

                @DoNotInline
                /* JADX INFO: renamed from: b */
                static Notification.MessagingStyle.Message m26693b(CharSequence charSequence, long j3, android.app.Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j3, person);
                }
            }

            /* JADX INFO: renamed from: a */
            static Bundle[] m26682a(List list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    bundleArr[i3] = ((Message) list.get(i3)).m26683h();
                }
                return bundleArr;
            }

            /* JADX INFO: renamed from: h */
            private Bundle m26683h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f35279a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f35280b);
                Person person = this.f35281c;
                if (person != null) {
                    bundle.putCharSequence("sender", person.m26810d());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", Api28Impl.m26692a(this.f35281c.m26815i()));
                    } else {
                        bundle.putBundle("person", this.f35281c.m26816j());
                    }
                }
                String str = this.f35283e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f35284f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f35282d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            /* JADX INFO: renamed from: b */
            public String m26684b() {
                return this.f35283e;
            }

            /* JADX INFO: renamed from: c */
            public Uri m26685c() {
                return this.f35284f;
            }

            /* JADX INFO: renamed from: d */
            public Person m26686d() {
                return this.f35281c;
            }

            /* JADX INFO: renamed from: e */
            public CharSequence m26687e() {
                return this.f35279a;
            }

            /* JADX INFO: renamed from: f */
            public long m26688f() {
                return this.f35280b;
            }

            /* JADX INFO: renamed from: g */
            Notification.MessagingStyle.Message m26689g() {
                Notification.MessagingStyle.Message messageM26690a;
                Person personM26686d = m26686d();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageM26690a = Api28Impl.m26693b(m26687e(), m26688f(), personM26686d != null ? personM26686d.m26815i() : null);
                } else {
                    messageM26690a = Api24Impl.m26690a(m26687e(), m26688f(), personM26686d != null ? personM26686d.m26810d() : null);
                }
                if (m26684b() != null) {
                    Api24Impl.m26691b(messageM26690a, m26684b(), m26685c());
                }
                return messageM26690a;
            }
        }

        /* JADX INFO: renamed from: q */
        private Message m26670q() {
            for (int size = this.f35274e.size() - 1; size >= 0; size--) {
                Message message = (Message) this.f35274e.get(size);
                if (message.m26686d() != null && !TextUtils.isEmpty(message.m26686d().m26810d())) {
                    return message;
                }
            }
            if (this.f35274e.isEmpty()) {
                return null;
            }
            List list = this.f35274e;
            return (Message) list.get(list.size() - 1);
        }

        /* JADX INFO: renamed from: r */
        private boolean m26671r() {
            for (int size = this.f35274e.size() - 1; size >= 0; size--) {
                Message message = (Message) this.f35274e.get(size);
                if (message.m26686d() != null && message.m26686d().m26810d() == null) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: t */
        private TextAppearanceSpan m26672t(int i3) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i3), null);
        }

        /* JADX INFO: renamed from: u */
        private CharSequence m26673u(Message message) {
            BidiFormatter bidiFormatterM27555c = BidiFormatter.m27555c();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequenceM26810d = message.m26686d() == null ? "" : message.m26686d().m26810d();
            int iM26591d = -16777216;
            if (TextUtils.isEmpty(charSequenceM26810d)) {
                charSequenceM26810d = this.f35276g.m26810d();
                if (this.f35285a.m26591d() != 0) {
                    iM26591d = this.f35285a.m26591d();
                }
            }
            CharSequence charSequenceM27560h = bidiFormatterM27555c.m27560h(charSequenceM26810d);
            spannableStringBuilder.append(charSequenceM27560h);
            spannableStringBuilder.setSpan(m26672t(iM26591d), spannableStringBuilder.length() - charSequenceM27560h.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(bidiFormatterM27555c.m27560h(message.m26687e() != null ? message.m26687e() : ""));
            return spannableStringBuilder;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: a */
        public void mo26552a(Bundle bundle) {
            super.mo26552a(bundle);
            bundle.putCharSequence(NotificationCompat.EXTRA_SELF_DISPLAY_NAME, this.f35276g.m26810d());
            bundle.putBundle(NotificationCompat.EXTRA_MESSAGING_STYLE_USER, this.f35276g.m26816j());
            bundle.putCharSequence(NotificationCompat.EXTRA_HIDDEN_CONVERSATION_TITLE, this.f35277h);
            if (this.f35277h != null && this.f35278i.booleanValue()) {
                bundle.putCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE, this.f35277h);
            }
            if (!this.f35274e.isEmpty()) {
                bundle.putParcelableArray(NotificationCompat.EXTRA_MESSAGES, Message.m26682a(this.f35274e));
            }
            if (!this.f35275f.isEmpty()) {
                bundle.putParcelableArray(NotificationCompat.EXTRA_HISTORIC_MESSAGES, Message.m26682a(this.f35275f));
            }
            Boolean bool = this.f35278i;
            if (bool != null) {
                bundle.putBoolean(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION, bool.booleanValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            m26675v(m26674s());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 24) {
                Notification.MessagingStyle messagingStyleM26680a = i3 >= 28 ? Api28Impl.m26680a(this.f35276g.m26815i()) : Api24Impl.m26677b(this.f35276g.m26810d());
                Iterator it = this.f35274e.iterator();
                while (it.hasNext()) {
                    Api24Impl.m26676a(AbstractC1955i.m26884a(messagingStyleM26680a), ((Message) it.next()).m26689g());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator it2 = this.f35275f.iterator();
                    while (it2.hasNext()) {
                        Api26Impl.m26679a(AbstractC1955i.m26884a(messagingStyleM26680a), ((Message) it2.next()).m26689g());
                    }
                }
                if (this.f35278i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    Api24Impl.m26678c(AbstractC1955i.m26884a(messagingStyleM26680a), this.f35277h);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    Api28Impl.m26681b(AbstractC1955i.m26884a(messagingStyleM26680a), this.f35278i.booleanValue());
                }
                messagingStyleM26680a.setBuilder(notificationBuilderWithBuilderAccessor.mo26462a());
                return;
            }
            Message messageM26670q = m26670q();
            if (this.f35277h != null && this.f35278i.booleanValue()) {
                notificationBuilderWithBuilderAccessor.mo26462a().setContentTitle(this.f35277h);
            } else if (messageM26670q != null) {
                notificationBuilderWithBuilderAccessor.mo26462a().setContentTitle("");
                if (messageM26670q.m26686d() != null) {
                    notificationBuilderWithBuilderAccessor.mo26462a().setContentTitle(messageM26670q.m26686d().m26810d());
                }
            }
            if (messageM26670q != null) {
                notificationBuilderWithBuilderAccessor.mo26462a().setContentText(this.f35277h != null ? m26673u(messageM26670q) : messageM26670q.m26687e());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z2 = this.f35277h != null || m26671r();
            for (int size = this.f35274e.size() - 1; size >= 0; size--) {
                Message message = (Message) this.f35274e.get(size);
                CharSequence charSequenceM26673u = z2 ? m26673u(message) : message.m26687e();
                if (size != this.f35274e.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) "\n");
                }
                spannableStringBuilder.insert(0, charSequenceM26673u);
            }
            new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.mo26462a()).setBigContentTitle(null).bigText(spannableStringBuilder);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: k */
        protected String mo26545k() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        /* JADX INFO: renamed from: s */
        public boolean m26674s() {
            Builder builder = this.f35285a;
            if (builder != null && builder.f35237a.getApplicationInfo().targetSdkVersion < 28 && this.f35278i == null) {
                return this.f35277h != null;
            }
            Boolean bool = this.f35278i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        /* JADX INFO: renamed from: v */
        public MessagingStyle m26675v(boolean z2) {
            this.f35278i = Boolean.valueOf(z2);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NotificationVisibility {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ServiceNotificationBehavior {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface StreamType {
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class Style {

        /* JADX INFO: renamed from: a */
        protected Builder f35285a;

        /* JADX INFO: renamed from: b */
        CharSequence f35286b;

        /* JADX INFO: renamed from: c */
        CharSequence f35287c;

        /* JADX INFO: renamed from: d */
        boolean f35288d = false;

        /* JADX INFO: loaded from: classes.dex */
        @RequiresApi
        static class Api24Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static void m26704a(RemoteViews remoteViews, int i3, boolean z2) {
                remoteViews.setChronometerCountDown(i3, z2);
            }
        }

        /* JADX INFO: renamed from: e */
        private int m26694e() {
            Resources resources = this.f35285a.f35237a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f34964i);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.f34965j);
            float fM26695f = (m26695f(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - fM26695f) * dimensionPixelSize) + (fM26695f * dimensionPixelSize2));
        }

        /* JADX INFO: renamed from: f */
        private static float m26695f(float f3, float f4, float f5) {
            if (f3 < f4) {
                return f4;
            }
            return f3 > f5 ? f5 : f3;
        }

        /* JADX INFO: renamed from: g */
        private Bitmap m26696g(int i3, int i4, int i5) {
            return m26697i(IconCompat.m27222k(this.f35285a.f35237a, i3), i4, i5);
        }

        /* JADX INFO: renamed from: i */
        private Bitmap m26697i(IconCompat iconCompat, int i3, int i4) {
            Drawable drawableM27233t = iconCompat.m27233t(this.f35285a.f35237a);
            int intrinsicWidth = i4 == 0 ? drawableM27233t.getIntrinsicWidth() : i4;
            if (i4 == 0) {
                i4 = drawableM27233t.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i4, Bitmap.Config.ARGB_8888);
            drawableM27233t.setBounds(0, 0, intrinsicWidth, i4);
            if (i3 != 0) {
                drawableM27233t.mutate().setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
            }
            drawableM27233t.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        /* JADX INFO: renamed from: j */
        private Bitmap m26698j(int i3, int i4, int i5, int i6) {
            int i7 = R.drawable.f34969d;
            if (i6 == 0) {
                i6 = 0;
            }
            Bitmap bitmapM26696g = m26696g(i7, i6, i4);
            Canvas canvas = new Canvas(bitmapM26696g);
            Drawable drawableMutate = this.f35285a.f35237a.getResources().getDrawable(i3).mutate();
            drawableMutate.setFilterBitmap(true);
            int i8 = (i4 - i5) / 2;
            int i9 = i5 + i8;
            drawableMutate.setBounds(i8, i8, i9, i9);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapM26696g;
        }

        /* JADX INFO: renamed from: l */
        private void m26699l(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(R.id.f35017k0, 8);
            remoteViews.setViewVisibility(R.id.f35013i0, 8);
            remoteViews.setViewVisibility(R.id.f35011h0, 8);
        }

        /* JADX INFO: renamed from: a */
        public void mo26552a(Bundle bundle) {
            if (this.f35288d) {
                bundle.putCharSequence(NotificationCompat.EXTRA_SUMMARY_TEXT, this.f35287c);
            }
            CharSequence charSequence = this.f35286b;
            if (charSequence != null) {
                bundle.putCharSequence(NotificationCompat.EXTRA_TITLE_BIG, charSequence);
            }
            String strMo26545k = mo26545k();
            if (strMo26545k != null) {
                bundle.putString(NotificationCompat.EXTRA_COMPAT_TEMPLATE, strMo26545k);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo26544b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        }

        /* JADX WARN: Code duplicated, block: B:34:0x010a  */
        /* JADX WARN: Code duplicated, block: B:36:0x0115  */
        /* JADX WARN: Code duplicated, block: B:38:0x0121  */
        /* JADX WARN: Code duplicated, block: B:40:0x0138  */
        /* JADX WARN: Code duplicated, block: B:43:0x0149  */
        /* JADX WARN: Code duplicated, block: B:45:0x014f  */
        /* JADX WARN: Code duplicated, block: B:50:0x0182  */
        /* JADX WARN: Code duplicated, block: B:51:0x0195  */
        /* JADX WARN: Code duplicated, block: B:54:0x019a  */
        /* JADX WARN: Code duplicated, block: B:55:0x019c  */
        /* JADX WARN: Code duplicated, block: B:59:0x01a6  */
        /* JADX INFO: renamed from: c */
        public RemoteViews m26700c(boolean z2, int i3, boolean z3) {
            boolean z4;
            boolean z5;
            CharSequence charSequence;
            int i4;
            boolean z6;
            CharSequence charSequence2;
            Resources resources = this.f35285a.f35237a.getResources();
            RemoteViews remoteViews = new RemoteViews(this.f35285a.f35237a.getPackageName(), i3);
            this.f35285a.m26595h();
            int i5 = Build.VERSION.SDK_INT;
            Builder builder = this.f35285a;
            if (builder.f35246j != null) {
                remoteViews.setViewVisibility(R.id.f34983N, 0);
                remoteViews.setImageViewBitmap(R.id.f34983N, m26702h(this.f35285a.f35246j, 0));
                if (z2 && this.f35285a.f35233U.icon != 0) {
                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f34960e);
                    int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(R.dimen.f34961f) * 2);
                    Builder builder2 = this.f35285a;
                    remoteViews.setImageViewBitmap(R.id.f34989T, m26698j(builder2.f35233U.icon, dimensionPixelSize, dimensionPixelSize2, builder2.m26591d()));
                    remoteViews.setViewVisibility(R.id.f34989T, 0);
                }
            } else if (z2 && builder.f35233U.icon != 0) {
                remoteViews.setViewVisibility(R.id.f34983N, 0);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.f34959d) - resources.getDimensionPixelSize(R.dimen.f34958c);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.f34962g);
                Builder builder3 = this.f35285a;
                remoteViews.setImageViewBitmap(R.id.f34983N, m26698j(builder3.f35233U.icon, dimensionPixelSize3, dimensionPixelSize4, builder3.m26591d()));
            }
            CharSequence charSequence3 = this.f35285a.f35241e;
            if (charSequence3 != null) {
                remoteViews.setTextViewText(R.id.f35017k0, charSequence3);
            }
            CharSequence charSequence4 = this.f35285a.f35242f;
            boolean z7 = true;
            if (charSequence4 != null) {
                remoteViews.setTextViewText(R.id.f35011h0, charSequence4);
                z4 = true;
            } else {
                z4 = false;
            }
            Builder builder4 = this.f35285a;
            CharSequence charSequence5 = builder4.f35247k;
            if (charSequence5 == null) {
                if (builder4.f35248l > 0) {
                    if (this.f35285a.f35248l > resources.getInteger(R.integer.f35033a)) {
                        remoteViews.setTextViewText(R.id.f34984O, resources.getString(R.string.f35044h));
                    } else {
                        remoteViews.setTextViewText(R.id.f34984O, NumberFormat.getIntegerInstance().format(this.f35285a.f35248l));
                    }
                    remoteViews.setViewVisibility(R.id.f34984O, 0);
                } else {
                    remoteViews.setViewVisibility(R.id.f34984O, 8);
                    z5 = false;
                }
                charSequence = this.f35285a.f35254r;
                if (charSequence != null) {
                    remoteViews.setTextViewText(R.id.f35011h0, charSequence);
                    charSequence2 = this.f35285a.f35242f;
                    if (charSequence2 != null) {
                        remoteViews.setTextViewText(R.id.f35013i0, charSequence2);
                        remoteViews.setViewVisibility(R.id.f35013i0, 0);
                        if (z3) {
                            remoteViews.setTextViewTextSize(R.id.f35011h0, 0, resources.getDimensionPixelSize(R.dimen.f34963h));
                        }
                        remoteViews.setViewPadding(R.id.f34985P, 0, 0, 0, 0);
                    } else {
                        remoteViews.setViewVisibility(R.id.f35013i0, 8);
                    }
                }
                if (this.f35285a.m26596i() != 0) {
                    z7 = z5;
                } else if (this.f35285a.f35251o) {
                    remoteViews.setViewVisibility(R.id.f34982M, 0);
                    remoteViews.setLong(R.id.f34982M, "setBase", this.f35285a.m26596i() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                    remoteViews.setBoolean(R.id.f34982M, "setStarted", true);
                    z6 = this.f35285a.f35252p;
                    if (z6 && i5 >= 24) {
                        Api24Impl.m26704a(remoteViews, R.id.f34982M, z6);
                    }
                } else {
                    remoteViews.setViewVisibility(R.id.f35015j0, 0);
                    remoteViews.setLong(R.id.f35015j0, "setTime", this.f35285a.m26596i());
                }
                int i6 = R.id.f34990U;
                if (z7) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                remoteViews.setViewVisibility(i6, i4);
                remoteViews.setViewVisibility(R.id.f34986Q, z4 ? 0 : 8);
                return remoteViews;
            }
            remoteViews.setTextViewText(R.id.f34984O, charSequence5);
            remoteViews.setViewVisibility(R.id.f34984O, 0);
            z4 = true;
            z5 = true;
            charSequence = this.f35285a.f35254r;
            if (charSequence != null) {
                remoteViews.setTextViewText(R.id.f35011h0, charSequence);
                charSequence2 = this.f35285a.f35242f;
                if (charSequence2 != null) {
                    remoteViews.setTextViewText(R.id.f35013i0, charSequence2);
                    remoteViews.setViewVisibility(R.id.f35013i0, 0);
                    if (z3) {
                        remoteViews.setTextViewTextSize(R.id.f35011h0, 0, resources.getDimensionPixelSize(R.dimen.f34963h));
                    }
                    remoteViews.setViewPadding(R.id.f34985P, 0, 0, 0, 0);
                } else {
                    remoteViews.setViewVisibility(R.id.f35013i0, 8);
                }
            }
            if (this.f35285a.m26596i() != 0) {
                z7 = z5;
            } else if (this.f35285a.f35251o) {
                remoteViews.setViewVisibility(R.id.f34982M, 0);
                remoteViews.setLong(R.id.f34982M, "setBase", this.f35285a.m26596i() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                remoteViews.setBoolean(R.id.f34982M, "setStarted", true);
                z6 = this.f35285a.f35252p;
                if (z6) {
                    Api24Impl.m26704a(remoteViews, R.id.f34982M, z6);
                }
            } else {
                remoteViews.setViewVisibility(R.id.f35015j0, 0);
                remoteViews.setLong(R.id.f35015j0, "setTime", this.f35285a.m26596i());
            }
            int i7 = R.id.f34990U;
            if (z7) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            remoteViews.setViewVisibility(i7, i4);
            remoteViews.setViewVisibility(R.id.f34986Q, z4 ? 0 : 8);
            return remoteViews;
        }

        /* JADX INFO: renamed from: d */
        public void m26701d(RemoteViews remoteViews, RemoteViews remoteViews2) {
            m26699l(remoteViews);
            remoteViews.removeAllViews(R.id.f34987R);
            remoteViews.addView(R.id.f34987R, remoteViews2.clone());
            remoteViews.setViewVisibility(R.id.f34987R, 0);
            remoteViews.setViewPadding(R.id.f34988S, 0, m26694e(), 0, 0);
        }

        /* JADX INFO: renamed from: h */
        Bitmap m26702h(IconCompat iconCompat, int i3) {
            return m26697i(iconCompat, i3, 0);
        }

        /* JADX INFO: renamed from: k */
        protected String mo26545k() {
            return null;
        }

        /* JADX INFO: renamed from: m */
        public RemoteViews mo26666m(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX INFO: renamed from: n */
        public RemoteViews mo26667n(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX INFO: renamed from: o */
        public RemoteViews mo26668o(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX INFO: renamed from: p */
        public void m26703p(Builder builder) {
            if (this.f35285a != builder) {
                this.f35285a = builder;
                if (builder != null) {
                    builder.m26582E(this);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class TvExtender implements Extender {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class WearableExtender implements Extender {

        /* JADX INFO: renamed from: c */
        private PendingIntent f35291c;

        /* JADX INFO: renamed from: e */
        private Bitmap f35293e;

        /* JADX INFO: renamed from: f */
        private int f35294f;

        /* JADX INFO: renamed from: j */
        private int f35298j;

        /* JADX INFO: renamed from: l */
        private int f35300l;

        /* JADX INFO: renamed from: m */
        private String f35301m;

        /* JADX INFO: renamed from: n */
        private String f35302n;

        /* JADX INFO: renamed from: a */
        private ArrayList f35289a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private int f35290b = 1;

        /* JADX INFO: renamed from: d */
        private ArrayList f35292d = new ArrayList();

        /* JADX INFO: renamed from: g */
        private int f35295g = 8388613;

        /* JADX INFO: renamed from: h */
        private int f35296h = -1;

        /* JADX INFO: renamed from: i */
        private int f35297i = 0;

        /* JADX INFO: renamed from: k */
        private int f35299k = 80;

        /* JADX INFO: loaded from: classes10.dex */
        @RequiresApi
        static class Api20Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Action.Builder m26706a(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static Notification.Action.Builder m26707b(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            @DoNotInline
            /* JADX INFO: renamed from: c */
            static Notification.Action m26708c(Notification.Action.Builder builder) {
                return builder.build();
            }

            @DoNotInline
            /* JADX INFO: renamed from: d */
            static Notification.Action.Builder m26709d(int i3, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i3, charSequence, pendingIntent);
            }

            @DoNotInline
            /* JADX INFO: renamed from: e */
            public static Action m26710e(ArrayList<Parcelable> arrayList, int i3) {
                return NotificationCompat.getActionCompatFromAction((Notification.Action) arrayList.get(i3));
            }
        }

        @RequiresApi
        static class Api23Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Action.Builder m26711a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }
        }

        @RequiresApi
        static class Api24Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Action.Builder m26712a(Notification.Action.Builder builder, boolean z2) {
                return builder.setAllowGeneratedReplies(z2);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @RequiresApi
        static class Api31Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static Notification.Action.Builder m26713a(Notification.Action.Builder builder, boolean z2) {
                return builder.setAuthenticationRequired(z2);
            }
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WearableExtender clone() {
            WearableExtender wearableExtender = new WearableExtender();
            wearableExtender.f35289a = new ArrayList(this.f35289a);
            wearableExtender.f35290b = this.f35290b;
            wearableExtender.f35291c = this.f35291c;
            wearableExtender.f35292d = new ArrayList(this.f35292d);
            wearableExtender.f35293e = this.f35293e;
            wearableExtender.f35294f = this.f35294f;
            wearableExtender.f35295g = this.f35295g;
            wearableExtender.f35296h = this.f35296h;
            wearableExtender.f35297i = this.f35297i;
            wearableExtender.f35298j = this.f35298j;
            wearableExtender.f35299k = this.f35299k;
            wearableExtender.f35300l = this.f35300l;
            wearableExtender.f35301m = this.f35301m;
            wearableExtender.f35302n = this.f35302n;
            return wearableExtender;
        }
    }

    @Deprecated
    public NotificationCompat() {
    }

    @Nullable
    public static Action getAction(@NonNull Notification notification, int i3) {
        return getActionCompatFromAction(notification.actions[i3]);
    }

    @NonNull
    @RequiresApi
    static Action getActionCompatFromAction(@NonNull Notification.Action action) {
        RemoteInput[] remoteInputArr;
        int i3;
        android.app.RemoteInput[] remoteInputArrM26526g = Api20Impl.m26526g(action);
        if (remoteInputArrM26526g == null) {
            remoteInputArr = null;
        } else {
            RemoteInput[] remoteInputArr2 = new RemoteInput[remoteInputArrM26526g.length];
            for (int i4 = 0; i4 < remoteInputArrM26526g.length; i4++) {
                android.app.RemoteInput remoteInput = remoteInputArrM26526g[i4];
                remoteInputArr2[i4] = new RemoteInput(Api20Impl.m26527h(remoteInput), Api20Impl.m26525f(remoteInput), Api20Impl.m26521b(remoteInput), Api20Impl.m26520a(remoteInput), Build.VERSION.SDK_INT >= 29 ? Api29Impl.m26540c(remoteInput) : 0, Api20Impl.m26523d(remoteInput), null);
            }
            remoteInputArr = remoteInputArr2;
        }
        int i5 = Build.VERSION.SDK_INT;
        boolean z2 = i5 >= 24 ? Api20Impl.m26522c(action).getBoolean("android.support.allowGeneratedReplies") || Api24Impl.m26530a(action) : Api20Impl.m26522c(action).getBoolean("android.support.allowGeneratedReplies");
        boolean z3 = Api20Impl.m26522c(action).getBoolean("android.support.action.showsUserInterface", true);
        int iM26537a = i5 >= 28 ? Api28Impl.m26537a(action) : Api20Impl.m26522c(action).getInt("android.support.action.semanticAction", 0);
        boolean zM26542e = i5 >= 29 ? Api29Impl.m26542e(action) : false;
        boolean zM26543a = i5 >= 31 ? Api31Impl.m26543a(action) : false;
        if (i5 < 23) {
            return new Action(action.icon, action.title, action.actionIntent, Api20Impl.m26522c(action), remoteInputArr, (RemoteInput[]) null, z2, iM26537a, z3, zM26542e, zM26543a);
        }
        if (Api23Impl.m26529a(action) != null || (i3 = action.icon) == 0) {
            return new Action(Api23Impl.m26529a(action) != null ? IconCompat.m27215d(Api23Impl.m26529a(action)) : null, action.title, action.actionIntent, Api20Impl.m26522c(action), remoteInputArr, (RemoteInput[]) null, z2, iM26537a, z3, zM26542e, zM26543a);
        }
        return new Action(i3, action.title, action.actionIntent, Api20Impl.m26522c(action), remoteInputArr, (RemoteInput[]) null, z2, iM26537a, z3, zM26542e, zM26543a);
    }

    public static int getActionCount(@NonNull Notification notification) {
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr.length;
        }
        return 0;
    }

    public static boolean getAllowSystemGeneratedContextualActions(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return Api29Impl.m26538a(notification);
        }
        return false;
    }

    public static boolean getAutoCancel(@NonNull Notification notification) {
        return (notification.flags & 16) != 0;
    }

    public static int getBadgeIconType(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.m26531a(notification);
        }
        return 0;
    }

    @Nullable
    public static BubbleMetadata getBubbleMetadata(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return BubbleMetadata.m26554a(Api29Impl.m26539b(notification));
        }
        return null;
    }

    @Nullable
    public static String getCategory(@NonNull Notification notification) {
        return notification.category;
    }

    @Nullable
    public static String getChannelId(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.m26532b(notification);
        }
        return null;
    }

    public static int getColor(@NonNull Notification notification) {
        return notification.color;
    }

    @Nullable
    public static CharSequence getContentInfo(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_INFO_TEXT);
    }

    @Nullable
    public static CharSequence getContentText(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_TEXT);
    }

    @Nullable
    public static CharSequence getContentTitle(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_TITLE);
    }

    @Nullable
    public static Bundle getExtras(@NonNull Notification notification) {
        return notification.extras;
    }

    @Nullable
    public static String getGroup(@NonNull Notification notification) {
        return Api20Impl.m26524e(notification);
    }

    public static int getGroupAlertBehavior(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.m26533c(notification);
        }
        return 0;
    }

    @RestrictTo
    static boolean getHighPriority(@NonNull Notification notification) {
        return (notification.flags & 128) != 0;
    }

    @NonNull
    @RequiresApi
    public static List<Action> getInvisibleActions(@NonNull Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle2 != null && (bundle = bundle2.getBundle("invisible_actions")) != null) {
            for (int i3 = 0; i3 < bundle.size(); i3++) {
                arrayList.add(NotificationCompatJellybean.m26762c(bundle.getBundle(Integer.toString(i3))));
            }
        }
        return arrayList;
    }

    public static boolean getLocalOnly(@NonNull Notification notification) {
        return (notification.flags & 256) != 0;
    }

    @Nullable
    public static LocusIdCompat getLocusId(@NonNull Notification notification) {
        LocusId locusIdM26541d;
        if (Build.VERSION.SDK_INT < 29 || (locusIdM26541d = Api29Impl.m26541d(notification)) == null) {
            return null;
        }
        return LocusIdCompat.m26920c(locusIdM26541d);
    }

    @NonNull
    static Notification[] getNotificationArrayFromBundle(@NonNull Bundle bundle, @NonNull String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Notification[]) || parcelableArray == null) {
            return (Notification[]) parcelableArray;
        }
        Notification[] notificationArr = new Notification[parcelableArray.length];
        for (int i3 = 0; i3 < parcelableArray.length; i3++) {
            notificationArr[i3] = (Notification) parcelableArray[i3];
        }
        bundle.putParcelableArray(str, notificationArr);
        return notificationArr;
    }

    public static boolean getOngoing(@NonNull Notification notification) {
        return (notification.flags & 2) != 0;
    }

    public static boolean getOnlyAlertOnce(@NonNull Notification notification) {
        return (notification.flags & 8) != 0;
    }

    @NonNull
    public static List<Person> getPeople(@NonNull Notification notification) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 28) {
            ArrayList parcelableArrayList = notification.extras.getParcelableArrayList(EXTRA_PEOPLE_LIST);
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(Person.m26807a(AbstractC1953g.m26882a(it.next())));
                }
            }
        } else {
            String[] stringArray = notification.extras.getStringArray(EXTRA_PEOPLE);
            if (stringArray != null && stringArray.length != 0) {
                for (String str : stringArray) {
                    arrayList.add(new Person.Builder().m26827g(str).m26821a());
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static Notification getPublicVersion(@NonNull Notification notification) {
        return notification.publicVersion;
    }

    @Nullable
    public static CharSequence getSettingsText(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.m26534d(notification);
        }
        return null;
    }

    @Nullable
    public static String getShortcutId(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.m26535e(notification);
        }
        return null;
    }

    public static boolean getShowWhen(@NonNull Notification notification) {
        return notification.extras.getBoolean(EXTRA_SHOW_WHEN);
    }

    @Nullable
    public static String getSortKey(@NonNull Notification notification) {
        return Api20Impl.m26528i(notification);
    }

    @Nullable
    public static CharSequence getSubText(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_SUB_TEXT);
    }

    public static long getTimeoutAfter(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.m26536f(notification);
        }
        return 0L;
    }

    public static boolean getUsesChronometer(@NonNull Notification notification) {
        return notification.extras.getBoolean(EXTRA_SHOW_CHRONOMETER);
    }

    public static int getVisibility(@NonNull Notification notification) {
        return notification.visibility;
    }

    public static boolean isGroupSummary(@NonNull Notification notification) {
        return (notification.flags & 512) != 0;
    }

    @Nullable
    public static Bitmap reduceLargeIconSize(@NonNull Context context, @Nullable Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f34957b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.f34956a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }
}

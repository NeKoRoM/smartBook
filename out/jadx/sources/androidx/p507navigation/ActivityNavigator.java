package androidx.p507navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Navigator.Name("activity")
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001f !B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\""}, m150671d2 = {"Landroidx/navigation/ActivityNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/ActivityNavigator$Destination;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "l", "()Landroidx/navigation/ActivityNavigator$Destination;", "", CampaignEx.JSON_KEY_AD_K, "()Z", "destination", "Landroid/os/Bundle;", "args", "Landroidx/navigation/NavOptions;", "navOptions", "Landroidx/navigation/Navigator$Extras;", "navigatorExtras", "Landroidx/navigation/NavDestination;", "m", "(Landroidx/navigation/ActivityNavigator$Destination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Landroidx/navigation/NavDestination;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/Activity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/app/Activity;", "hostActivity", "e", "Companion", "Destination", "Extras", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class ActivityNavigator extends Navigator<Destination> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Activity hostActivity;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R(\u00102\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R(\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010-\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010$R(\u00106\u001a\u0004\u0018\u00010\u00162\b\u0010-\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R(\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010-\u001a\u0004\u0018\u00010\b8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u00104\u001a\u0004\b:\u0010$¨\u0006;"}, m150671d2 = {"Landroidx/navigation/ActivityNavigator$Destination;", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/Navigator;", "activityNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "Landroid/content/Context;", "context", "", "pattern", "N", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "dataPattern", "S", "(Ljava/lang/String;)Landroidx/navigation/ActivityNavigator$Destination;", "Landroid/util/AttributeSet;", "attrs", "", "B", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroid/content/ComponentName;", "name", "P", "(Landroid/content/ComponentName;)Landroidx/navigation/ActivityNavigator$Destination;", "action", "O", "Landroid/net/Uri;", "data", "R", "(Landroid/net/Uri;)Landroidx/navigation/ActivityNavigator$Destination;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Z", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Intent;", "<set-?>", "o", "Landroid/content/Intent;", "M", "()Landroid/content/Intent;", "intent", TtmlNode.TAG_P, "Ljava/lang/String;", "L", "component", "Landroid/content/ComponentName;", "I", "()Landroid/content/ComponentName;", "H", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @NavDestination.ClassType
    @SourceDebugExtension
    public static class Destination extends NavDestination {

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private Intent intent;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private String dataPattern;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Destination(Navigator activityNavigator) {
            super(activityNavigator);
            Intrinsics.m151744j(activityNavigator, "activityNavigator");
        }

        /* JADX INFO: renamed from: N */
        private final String m38507N(Context context, String pattern) {
            if (pattern == null) {
                return null;
            }
            String packageName = context.getPackageName();
            Intrinsics.m151743i(packageName, "context.packageName");
            return StringsKt.m157963J(pattern, "${applicationId}", packageName, false, 4, null);
        }

        @Override // androidx.p507navigation.NavDestination
        /* JADX INFO: renamed from: B */
        public void mo38508B(Context context, AttributeSet attrs) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(attrs, "attrs");
            super.mo38508B(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R.styleable.f45959a);
            Intrinsics.m151743i(typedArrayObtainAttributes, "context.resources.obtain…leable.ActivityNavigator)");
            m38518T(m38507N(context, typedArrayObtainAttributes.getString(R.styleable.f45964f)));
            String string = typedArrayObtainAttributes.getString(R.styleable.f45960b);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                m38515P(new ComponentName(context, string));
            }
            m38514O(typedArrayObtainAttributes.getString(R.styleable.f45961c));
            String strM38507N = m38507N(context, typedArrayObtainAttributes.getString(R.styleable.f45962d));
            if (strM38507N != null) {
                m38516R(Uri.parse(strM38507N));
            }
            m38517S(m38507N(context, typedArrayObtainAttributes.getString(R.styleable.f45963e)));
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.p507navigation.NavDestination
        /* JADX INFO: renamed from: G */
        public boolean mo38509G() {
            return false;
        }

        /* JADX INFO: renamed from: H */
        public final String m38510H() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        /* JADX INFO: renamed from: I */
        public final ComponentName m38511I() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        /* JADX INFO: renamed from: L, reason: from getter */
        public final String getDataPattern() {
            return this.dataPattern;
        }

        /* JADX INFO: renamed from: M, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        /* JADX INFO: renamed from: O */
        public final Destination m38514O(String action) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m151741g(intent);
            intent.setAction(action);
            return this;
        }

        /* JADX INFO: renamed from: P */
        public final Destination m38515P(ComponentName name) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m151741g(intent);
            intent.setComponent(name);
            return this;
        }

        /* JADX INFO: renamed from: R */
        public final Destination m38516R(Uri data) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m151741g(intent);
            intent.setData(data);
            return this;
        }

        /* JADX INFO: renamed from: S */
        public final Destination m38517S(String dataPattern) {
            this.dataPattern = dataPattern;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public final Destination m38518T(String packageName) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m151741g(intent);
            intent.setPackage(packageName);
            return this;
        }

        @Override // androidx.p507navigation.NavDestination
        public boolean equals(Object other) {
            boolean zFilterEquals;
            if (this == other) {
                return true;
            }
            if (other != null && (other instanceof Destination) && super.equals(other)) {
                Intent intent = this.intent;
                if (intent != null) {
                    zFilterEquals = intent.filterEquals(((Destination) other).intent);
                } else {
                    zFilterEquals = ((Destination) other).intent == null;
                }
                if (zFilterEquals && Intrinsics.m151739e(this.dataPattern, ((Destination) other).dataPattern)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.p507navigation.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.intent;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.dataPattern;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.p507navigation.NavDestination
        public String toString() {
            ComponentName componentNameM38511I = m38511I();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (componentNameM38511I != null) {
                sb.append(" class=");
                sb.append(componentNameM38511I.getClassName());
            } else {
                String strM38510H = m38510H();
                if (strM38510H != null) {
                    sb.append(" action=");
                    sb.append(strM38510H);
                }
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\r"}, m150671d2 = {"Landroidx/navigation/ActivityNavigator$Extras;", "Landroidx/navigation/Navigator$Extras;", "", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "flags", "Landroidx/core/app/ActivityOptionsCompat;", "Landroidx/core/app/ActivityOptionsCompat;", "()Landroidx/core/app/ActivityOptionsCompat;", "activityOptions", "Builder", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Extras implements Navigator.Extras {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int flags;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ActivityOptionsCompat activityOptions;

        @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Landroidx/navigation/ActivityNavigator$Extras$Builder;", "", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Builder {
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ActivityOptionsCompat getActivityOptions() {
            return this.activityOptions;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFlags() {
            return this.flags;
        }
    }

    public ActivityNavigator(Context context) {
        Intrinsics.m151744j(context, "context");
        this.context = context;
        for (Object obj : SequencesKt.m157785i(context, new Function1<Context, Context>() { // from class: androidx.navigation.ActivityNavigator$hostActivity$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final android.content.Context invoke(android.content.Context it) {
                Intrinsics.m151744j(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            }
        })) {
            if (((Context) obj) instanceof Activity) {
                this.hostActivity = (Activity) obj;
            }
        }
        obj = null;
        this.hostActivity = (Activity) obj;
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: k */
    public boolean mo38504k() {
        Activity activity = this.hostActivity;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Destination mo38502a() {
        return new Destination(this);
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public NavDestination mo38503d(Destination destination, Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        ActivityOptionsCompat activityOptions;
        Intent intent;
        int intExtra;
        Intrinsics.m151744j(destination, "destination");
        if (destination.getIntent() == null) {
            throw new IllegalStateException(("Destination " + destination.getId() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.getIntent());
        if (args != null) {
            intent2.putExtras(args);
            String dataPattern = destination.getDataPattern();
            if (dataPattern != null && dataPattern.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(dataPattern);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (!args.containsKey(strGroup)) {
                        throw new IllegalArgumentException("Could not find " + strGroup + " in " + args + " to fill data pattern " + dataPattern);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(String.valueOf(args.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z2 = navigatorExtras instanceof Extras;
        if (z2) {
            intent2.addFlags(((Extras) navigatorExtras).getFlags());
        }
        if (this.hostActivity == null) {
            intent2.addFlags(DriveFile.MODE_READ_ONLY);
        }
        if (navOptions != null && navOptions.getSingleTop()) {
            intent2.addFlags(DriveFile.MODE_WRITE_ONLY);
        }
        Activity activity = this.hostActivity;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.getId());
        Resources resources = this.context.getResources();
        if (navOptions != null) {
            int popEnterAnim = navOptions.getPopEnterAnim();
            int popExitAnim = navOptions.getPopExitAnim();
            if ((popEnterAnim <= 0 || !Intrinsics.m151739e(resources.getResourceTypeName(popEnterAnim), "animator")) && (popExitAnim <= 0 || !Intrinsics.m151739e(resources.getResourceTypeName(popExitAnim), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", popEnterAnim);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", popExitAnim);
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(popEnterAnim) + " and popExit resource " + resources.getResourceName(popExitAnim) + " when launching " + destination);
            }
        }
        if (!z2 || (activityOptions = ((Extras) navigatorExtras).getActivityOptions()) == null) {
            this.context.startActivity(intent2);
        } else {
            ContextCompat.startActivity(this.context, intent2, activityOptions.mo26374b());
        }
        if (navOptions == null || this.hostActivity == null) {
            return null;
        }
        int enterAnim = navOptions.getEnterAnim();
        int exitAnim = navOptions.getExitAnim();
        if ((enterAnim <= 0 || !Intrinsics.m151739e(resources.getResourceTypeName(enterAnim), "animator")) && (exitAnim <= 0 || !Intrinsics.m151739e(resources.getResourceTypeName(exitAnim), "animator"))) {
            if (enterAnim < 0 && exitAnim < 0) {
                return null;
            }
            this.hostActivity.overridePendingTransition(RangesKt.m151903d(enterAnim, 0), RangesKt.m151903d(exitAnim, 0));
            return null;
        }
        Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(enterAnim) + " and exit resource " + resources.getResourceName(exitAnim) + "when launching " + destination);
        return null;
    }
}

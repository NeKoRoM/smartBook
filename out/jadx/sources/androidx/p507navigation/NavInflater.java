package androidx.p507navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.p507navigation.common.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0019\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J7\u0010!\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020#2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010'¨\u0006)"}, m150671d2 = {"Landroidx/navigation/NavInflater;", "", "Landroid/content/Context;", "context", "Landroidx/navigation/NavigatorProvider;", "navigatorProvider", "<init>", "(Landroid/content/Context;Landroidx/navigation/NavigatorProvider;)V", "Landroid/content/res/Resources;", "res", "Landroid/content/res/XmlResourceParser;", "parser", "Landroid/util/AttributeSet;", "attrs", "", "graphResId", "Landroidx/navigation/NavDestination;", "a", "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/NavDestination;", "dest", "", "f", "(Landroid/content/res/Resources;Landroidx/navigation/NavDestination;Landroid/util/AttributeSet;I)V", "Landroid/os/Bundle;", "bundle", "e", "(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "Landroidx/navigation/NavArgument;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/NavArgument;", "g", "(Landroid/content/res/Resources;Landroidx/navigation/NavDestination;Landroid/util/AttributeSet;)V", "c", "(Landroid/content/res/Resources;Landroidx/navigation/NavDestination;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V", "Landroidx/navigation/NavGraph;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroidx/navigation/NavGraph;", "Landroid/content/Context;", "Landroidx/navigation/NavigatorProvider;", "Companion", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavInflater {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f45874d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final NavigatorProvider navigatorProvider;

    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/navigation/NavInflater$Companion;", "", "<init>", "()V", "Landroid/util/TypedValue;", "value", "Landroidx/navigation/NavType;", "navType", "expectedNavType", "", "argType", "foundType", "a", "(Landroid/util/TypedValue;Landroidx/navigation/NavType;Landroidx/navigation/NavType;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/NavType;", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/String;", "TAG_ACTION", "TAG_ARGUMENT", "TAG_DEEP_LINK", "TAG_INCLUDE", "Ljava/lang/ThreadLocal;", "sTmpValue", "Ljava/lang/ThreadLocal;", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final NavType m38818a(TypedValue value, NavType navType, NavType expectedNavType, String argType, String foundType) throws XmlPullParserException {
            Intrinsics.m151744j(value, "value");
            Intrinsics.m151744j(expectedNavType, "expectedNavType");
            Intrinsics.m151744j(foundType, "foundType");
            if (navType == null || navType == expectedNavType) {
                return navType == null ? expectedNavType : navType;
            }
            throw new XmlPullParserException("Type is " + argType + " but found " + foundType + ": " + value.data);
        }
    }

    public NavInflater(Context context, NavigatorProvider navigatorProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(navigatorProvider, "navigatorProvider");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
    }

    /* JADX INFO: renamed from: a */
    private final NavDestination m38811a(Resources res, XmlResourceParser parser, AttributeSet attrs, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        NavigatorProvider navigatorProvider = this.navigatorProvider;
        String name = parser.getName();
        Intrinsics.m151743i(name, "parser.name");
        NavDestination navDestinationMo38502a = navigatorProvider.mo38733d(name).mo38502a();
        navDestinationMo38502a.mo38508B(this.context, attrs);
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = parser.getName();
                if (Intrinsics.m151739e("argument", name2)) {
                    m38815f(res, navDestinationMo38502a, attrs, graphResId);
                } else if (Intrinsics.m151739e("deepLink", name2)) {
                    m38816g(res, navDestinationMo38502a, attrs);
                } else if (Intrinsics.m151739e("action", name2)) {
                    m38812c(res, navDestinationMo38502a, attrs, parser, graphResId);
                } else if (Intrinsics.m151739e("include", name2) && (navDestinationMo38502a instanceof NavGraph)) {
                    TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, R.styleable.f45967i);
                    Intrinsics.m151743i(typedArrayObtainAttributes, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                    ((NavGraph) navDestinationMo38502a).m38778H(m38817b(typedArrayObtainAttributes.getResourceId(R.styleable.f45968j, 0)));
                    Unit unit = Unit.f175455a;
                    typedArrayObtainAttributes.recycle();
                } else if (navDestinationMo38502a instanceof NavGraph) {
                    ((NavGraph) navDestinationMo38502a).m38778H(m38811a(res, parser, attrs, graphResId));
                }
            }
        }
        return navDestinationMo38502a;
    }

    /* JADX INFO: renamed from: c */
    private final void m38812c(Resources res, NavDestination dest, AttributeSet attrs, XmlResourceParser parser, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        Context context = this.context;
        int[] NavAction = R.styleable.f45971a;
        Intrinsics.m151743i(NavAction, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, NavAction, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f45972b, 0);
        NavAction navAction = new NavAction(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f45973c, 0), null, null, 6, null);
        NavOptions.Builder builder = new NavOptions.Builder();
        builder.m38835d(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f45976f, false));
        builder.m38842l(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f45982l, false));
        builder.m38838g(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f45979i, -1), typedArrayObtainStyledAttributes.getBoolean(R.styleable.f45980j, false), typedArrayObtainStyledAttributes.getBoolean(R.styleable.f45981k, false));
        builder.m38833b(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f45974d, -1));
        builder.m38834c(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f45975e, -1));
        builder.m38836e(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f45977g, -1));
        builder.m38837f(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f45978h, -1));
        navAction.m38534e(builder.m38832a());
        Bundle bundle = new Bundle();
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && Intrinsics.m151739e("argument", parser.getName())) {
                m38814e(res, bundle, attrs, graphResId);
            }
        }
        if (!bundle.isEmpty()) {
            navAction.m38533d(bundle);
        }
        dest.m38744C(resourceId, navAction);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: d */
    private final NavArgument m38813d(TypedArray a3, Resources res, int graphResId) throws XmlPullParserException {
        NavArgument.Builder builder = new NavArgument.Builder();
        int i3 = 0;
        builder.m38546c(a3.getBoolean(R.styleable.f45987q, false));
        ThreadLocal threadLocal = f45874d;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = a3.getString(R.styleable.f45986p);
        Object objMo39096l = null;
        NavType navTypeM38865a = string != null ? NavType.INSTANCE.m38865a(string, res.getResourcePackageName(graphResId)) : null;
        if (a3.getValue(R.styleable.f45985o, typedValue)) {
            NavType navType = NavType.f45916e;
            if (navTypeM38865a == navType) {
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    i3 = i4;
                } else if (typedValue.type != 16 || typedValue.data != 0) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + navTypeM38865a.getName() + ". Must be a reference to a resource.");
                }
                objMo39096l = Integer.valueOf(i3);
            } else {
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    if (navTypeM38865a != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + navTypeM38865a.getName() + ". You must use a \"" + navType.getName() + "\" type to reference other resources.");
                    }
                    objMo39096l = Integer.valueOf(i5);
                    navTypeM38865a = navType;
                } else if (navTypeM38865a == NavType.f45928q) {
                    objMo39096l = a3.getString(R.styleable.f45985o);
                } else {
                    int i6 = typedValue.type;
                    if (i6 == 3) {
                        String string2 = typedValue.string.toString();
                        if (navTypeM38865a == null) {
                            navTypeM38865a = NavType.INSTANCE.m38866b(string2);
                        }
                        objMo39096l = navTypeM38865a.mo39096l(string2);
                    } else if (i6 == 4) {
                        navTypeM38865a = INSTANCE.m38818a(typedValue, navTypeM38865a, NavType.f45922k, string, "float");
                        objMo39096l = Float.valueOf(typedValue.getFloat());
                    } else if (i6 == 5) {
                        navTypeM38865a = INSTANCE.m38818a(typedValue, navTypeM38865a, NavType.f45915d, string, "dimension");
                        objMo39096l = Integer.valueOf((int) typedValue.getDimension(res.getDisplayMetrics()));
                    } else if (i6 == 18) {
                        navTypeM38865a = INSTANCE.m38818a(typedValue, navTypeM38865a, NavType.f45925n, string, "boolean");
                        objMo39096l = Boolean.valueOf(typedValue.data != 0);
                    } else {
                        if (i6 < 16 || i6 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                        }
                        NavType navType2 = NavType.f45922k;
                        if (navTypeM38865a == navType2) {
                            navTypeM38865a = INSTANCE.m38818a(typedValue, navTypeM38865a, navType2, string, "float");
                            objMo39096l = Float.valueOf(typedValue.data);
                        } else {
                            navTypeM38865a = INSTANCE.m38818a(typedValue, navTypeM38865a, NavType.f45915d, string, "integer");
                            objMo39096l = Integer.valueOf(typedValue.data);
                        }
                    }
                }
            }
        }
        if (objMo39096l != null) {
            builder.m38545b(objMo39096l);
        }
        if (navTypeM38865a != null) {
            builder.m38547d(navTypeM38865a);
        }
        return builder.m38544a();
    }

    /* JADX INFO: renamed from: e */
    private final void m38814e(Resources res, Bundle bundle, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, R.styleable.f45983m);
        Intrinsics.m151743i(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(R.styleable.f45984n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        Intrinsics.m151743i(string, "array.getString(R.stylea…uments must have a name\")");
        NavArgument navArgumentM38813d = m38813d(typedArrayObtainAttributes, res, graphResId);
        if (navArgumentM38813d.getIsDefaultValuePresent()) {
            navArgumentM38813d.m38542e(string, bundle);
        }
        Unit unit = Unit.f175455a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX INFO: renamed from: f */
    private final void m38815f(Resources res, NavDestination dest, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, R.styleable.f45983m);
        Intrinsics.m151743i(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(R.styleable.f45984n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        Intrinsics.m151743i(string, "array.getString(R.stylea…uments must have a name\")");
        dest.m38748b(string, m38813d(typedArrayObtainAttributes, res, graphResId));
        Unit unit = Unit.f175455a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX INFO: renamed from: g */
    private final void m38816g(Resources res, NavDestination dest, AttributeSet attrs) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, R.styleable.f45988r);
        Intrinsics.m151743i(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
        String string = typedArrayObtainAttributes.getString(R.styleable.f45991u);
        String string2 = typedArrayObtainAttributes.getString(R.styleable.f45989s);
        String string3 = typedArrayObtainAttributes.getString(R.styleable.f45990t);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        NavDeepLink.Builder builder = new NavDeepLink.Builder();
        if (string != null) {
            String packageName = this.context.getPackageName();
            Intrinsics.m151743i(packageName, "context.packageName");
            builder.m38718d(StringsKt.m157963J(string, "${applicationId}", packageName, false, 4, null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.context.getPackageName();
            Intrinsics.m151743i(packageName2, "context.packageName");
            builder.m38716b(StringsKt.m157963J(string2, "${applicationId}", packageName2, false, 4, null));
        }
        if (string3 != null) {
            String packageName3 = this.context.getPackageName();
            Intrinsics.m151743i(packageName3, "context.packageName");
            builder.m38717c(StringsKt.m157963J(string3, "${applicationId}", packageName3, false, 4, null));
        }
        dest.m38749d(builder.m38715a());
        Unit unit = Unit.f175455a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final NavGraph m38817b(int graphResId) {
        int next;
        Resources res = this.context.getResources();
        XmlResourceParser xml = res.getXml(graphResId);
        Intrinsics.m151743i(xml, "res.getXml(graphResId)");
        AttributeSet attrs = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e3) {
                    throw new RuntimeException("Exception inflating " + res.getResourceName(graphResId) + " line " + xml.getLineNumber(), e3);
                }
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Intrinsics.m151743i(res, "res");
        Intrinsics.m151743i(attrs, "attrs");
        NavDestination navDestinationM38811a = m38811a(res, xml, attrs, graphResId);
        if (navDestinationM38811a instanceof NavGraph) {
            NavGraph navGraph = (NavGraph) navDestinationM38811a;
            xml.close();
            return navGraph;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}

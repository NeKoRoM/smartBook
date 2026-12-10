package androidx.core.view.accessibility;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
public class AccessibilityNodeInfoCompat {

    /* JADX INFO: renamed from: d */
    private static int f36104d;

    /* JADX INFO: renamed from: a */
    private final AccessibilityNodeInfo f36105a;

    /* JADX INFO: renamed from: b */
    public int f36106b = -1;

    /* JADX INFO: renamed from: c */
    private int f36107c = -1;

    /* JADX INFO: loaded from: classes11.dex */
    public static class AccessibilityActionCompat {

        /* JADX INFO: renamed from: A */
        public static final AccessibilityActionCompat f36108A;

        /* JADX INFO: renamed from: B */
        public static final AccessibilityActionCompat f36109B;

        /* JADX INFO: renamed from: C */
        public static final AccessibilityActionCompat f36110C;

        /* JADX INFO: renamed from: D */
        public static final AccessibilityActionCompat f36111D;

        /* JADX INFO: renamed from: E */
        public static final AccessibilityActionCompat f36112E;

        /* JADX INFO: renamed from: F */
        public static final AccessibilityActionCompat f36113F;

        /* JADX INFO: renamed from: G */
        public static final AccessibilityActionCompat f36114G;

        /* JADX INFO: renamed from: H */
        public static final AccessibilityActionCompat f36115H;

        /* JADX INFO: renamed from: I */
        public static final AccessibilityActionCompat f36116I;

        /* JADX INFO: renamed from: J */
        public static final AccessibilityActionCompat f36117J;

        /* JADX INFO: renamed from: K */
        public static final AccessibilityActionCompat f36118K;

        /* JADX INFO: renamed from: L */
        public static final AccessibilityActionCompat f36119L;

        /* JADX INFO: renamed from: M */
        public static final AccessibilityActionCompat f36120M;

        /* JADX INFO: renamed from: N */
        public static final AccessibilityActionCompat f36121N;

        /* JADX INFO: renamed from: O */
        public static final AccessibilityActionCompat f36122O;

        /* JADX INFO: renamed from: P */
        public static final AccessibilityActionCompat f36123P;

        /* JADX INFO: renamed from: Q */
        public static final AccessibilityActionCompat f36124Q;

        /* JADX INFO: renamed from: R */
        public static final AccessibilityActionCompat f36125R;

        /* JADX INFO: renamed from: S */
        public static final AccessibilityActionCompat f36126S;

        /* JADX INFO: renamed from: T */
        public static final AccessibilityActionCompat f36127T;

        /* JADX INFO: renamed from: U */
        public static final AccessibilityActionCompat f36128U;

        /* JADX INFO: renamed from: V */
        public static final AccessibilityActionCompat f36129V;

        /* JADX INFO: renamed from: e */
        public static final AccessibilityActionCompat f36130e = new AccessibilityActionCompat(1, null);

        /* JADX INFO: renamed from: f */
        public static final AccessibilityActionCompat f36131f = new AccessibilityActionCompat(2, null);

        /* JADX INFO: renamed from: g */
        public static final AccessibilityActionCompat f36132g = new AccessibilityActionCompat(4, null);

        /* JADX INFO: renamed from: h */
        public static final AccessibilityActionCompat f36133h = new AccessibilityActionCompat(8, null);

        /* JADX INFO: renamed from: i */
        public static final AccessibilityActionCompat f36134i = new AccessibilityActionCompat(16, null);

        /* JADX INFO: renamed from: j */
        public static final AccessibilityActionCompat f36135j = new AccessibilityActionCompat(32, null);

        /* JADX INFO: renamed from: k */
        public static final AccessibilityActionCompat f36136k = new AccessibilityActionCompat(64, null);

        /* JADX INFO: renamed from: l */
        public static final AccessibilityActionCompat f36137l = new AccessibilityActionCompat(128, null);

        /* JADX INFO: renamed from: m */
        public static final AccessibilityActionCompat f36138m = new AccessibilityActionCompat(256, (CharSequence) null, AccessibilityViewCommand.MoveAtGranularityArguments.class);

        /* JADX INFO: renamed from: n */
        public static final AccessibilityActionCompat f36139n = new AccessibilityActionCompat(512, (CharSequence) null, AccessibilityViewCommand.MoveAtGranularityArguments.class);

        /* JADX INFO: renamed from: o */
        public static final AccessibilityActionCompat f36140o = new AccessibilityActionCompat(1024, (CharSequence) null, AccessibilityViewCommand.MoveHtmlArguments.class);

        /* JADX INFO: renamed from: p */
        public static final AccessibilityActionCompat f36141p = new AccessibilityActionCompat(C13781a.f101803n, (CharSequence) null, AccessibilityViewCommand.MoveHtmlArguments.class);

        /* JADX INFO: renamed from: q */
        public static final AccessibilityActionCompat f36142q = new AccessibilityActionCompat(4096, null);

        /* JADX INFO: renamed from: r */
        public static final AccessibilityActionCompat f36143r = new AccessibilityActionCompat(Segment.SIZE, null);

        /* JADX INFO: renamed from: s */
        public static final AccessibilityActionCompat f36144s = new AccessibilityActionCompat(Http2.INITIAL_MAX_FRAME_SIZE, null);

        /* JADX INFO: renamed from: t */
        public static final AccessibilityActionCompat f36145t = new AccessibilityActionCompat(32768, null);

        /* JADX INFO: renamed from: u */
        public static final AccessibilityActionCompat f36146u = new AccessibilityActionCompat(65536, null);

        /* JADX INFO: renamed from: v */
        public static final AccessibilityActionCompat f36147v = new AccessibilityActionCompat(131072, (CharSequence) null, AccessibilityViewCommand.SetSelectionArguments.class);

        /* JADX INFO: renamed from: w */
        public static final AccessibilityActionCompat f36148w = new AccessibilityActionCompat(262144, null);

        /* JADX INFO: renamed from: x */
        public static final AccessibilityActionCompat f36149x = new AccessibilityActionCompat(524288, null);

        /* JADX INFO: renamed from: y */
        public static final AccessibilityActionCompat f36150y = new AccessibilityActionCompat(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, null);

        /* JADX INFO: renamed from: z */
        public static final AccessibilityActionCompat f36151z = new AccessibilityActionCompat(2097152, (CharSequence) null, AccessibilityViewCommand.SetTextArguments.class);

        /* JADX INFO: renamed from: a */
        final Object f36152a;

        /* JADX INFO: renamed from: b */
        private final int f36153b;

        /* JADX INFO: renamed from: c */
        private final Class f36154c;

        /* JADX INFO: renamed from: d */
        protected final AccessibilityViewCommand f36155d;

        static {
            int i3 = Build.VERSION.SDK_INT;
            f36108A = new AccessibilityActionCompat(i3 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null, null);
            f36109B = new AccessibilityActionCompat(i3 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, null, AccessibilityViewCommand.ScrollToPositionArguments.class);
            f36110C = new AccessibilityActionCompat(i3 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null, null);
            f36111D = new AccessibilityActionCompat(i3 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null, null);
            f36112E = new AccessibilityActionCompat(i3 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null, null);
            f36113F = new AccessibilityActionCompat(i3 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null, null);
            f36114G = new AccessibilityActionCompat(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f36115H = new AccessibilityActionCompat(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f36116I = new AccessibilityActionCompat(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f36117J = new AccessibilityActionCompat(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f36118K = new AccessibilityActionCompat(i3 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null, null);
            f36119L = new AccessibilityActionCompat(i3 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, AccessibilityViewCommand.SetProgressArguments.class);
            f36120M = new AccessibilityActionCompat(i3 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, AccessibilityViewCommand.MoveWindowArguments.class);
            f36121N = new AccessibilityActionCompat(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f36122O = new AccessibilityActionCompat(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f36123P = new AccessibilityActionCompat(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f36124Q = new AccessibilityActionCompat(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f36125R = new AccessibilityActionCompat(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f36126S = new AccessibilityActionCompat(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f36127T = new AccessibilityActionCompat(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f36128U = new AccessibilityActionCompat(i3 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f36129V = new AccessibilityActionCompat(i3 >= 34 ? Api34Impl.m28420a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public AccessibilityActionCompat(int i3, CharSequence charSequence) {
            this(null, i3, charSequence, null, null);
        }

        public AccessibilityActionCompat(int i3, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            this(null, i3, charSequence, accessibilityViewCommand, null);
        }

        private AccessibilityActionCompat(int i3, CharSequence charSequence, Class cls) {
            this(null, i3, charSequence, null, cls);
        }

        AccessibilityActionCompat(Object obj) {
            this(obj, 0, null, null, null);
        }

        AccessibilityActionCompat(Object obj, int i3, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand, Class cls) {
            this.f36153b = i3;
            this.f36155d = accessibilityViewCommand;
            if (obj == null) {
                this.f36152a = new AccessibilityNodeInfo.AccessibilityAction(i3, charSequence);
            } else {
                this.f36152a = obj;
            }
            this.f36154c = cls;
        }

        /* JADX INFO: renamed from: a */
        public AccessibilityActionCompat m28402a(CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            return new AccessibilityActionCompat(null, this.f36153b, charSequence, accessibilityViewCommand, this.f36154c);
        }

        /* JADX INFO: renamed from: b */
        public int m28403b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f36152a).getId();
        }

        /* JADX INFO: renamed from: c */
        public CharSequence m28404c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f36152a).getLabel();
        }

        /* JADX INFO: renamed from: d */
        public boolean m28405d(View view, Bundle bundle) {
            if (this.f36155d == null) {
                return false;
            }
            Class cls = this.f36154c;
            AccessibilityViewCommand.CommandArguments commandArguments = null;
            if (cls != null) {
                try {
                    AccessibilityViewCommand.CommandArguments commandArguments2 = (AccessibilityViewCommand.CommandArguments) cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        commandArguments2.m28442a(bundle);
                        commandArguments = commandArguments2;
                    } catch (Exception e3) {
                        e = e3;
                        commandArguments = commandArguments2;
                        Class cls2 = this.f36154c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
            return this.f36155d.mo28441a(view, commandArguments);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof AccessibilityActionCompat)) {
                return false;
            }
            AccessibilityActionCompat accessibilityActionCompat = (AccessibilityActionCompat) obj;
            Object obj2 = this.f36152a;
            if (obj2 == null) {
                return accessibilityActionCompat.f36152a == null;
            }
            return obj2.equals(accessibilityActionCompat.f36152a);
        }

        public int hashCode() {
            Object obj = this.f36152a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strM28302j = AccessibilityNodeInfoCompat.m28302j(this.f36153b);
            if (strM28302j.equals("ACTION_UNKNOWN") && m28404c() != null) {
                strM28302j = m28404c().toString();
            }
            sb.append(strM28302j);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static CollectionItemInfoCompat m28406a(int i3, int i4, int i5, int i6, boolean z2, boolean z3) {
            return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, i4, i5, i6, z2, z3));
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static Object m28407a(int i3, float f3, float f4, float f5) {
            return new AccessibilityNodeInfo.RangeInfo(i3, f3, f4, f5);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static CharSequence m28408b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static void m28409c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static CollectionItemInfoCompat m28410a(boolean z2, int i3, int i4, int i5, int i6, boolean z3, String str, String str2) {
            return new CollectionItemInfoCompat(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z2).setColumnIndex(i3).setRowIndex(i4).setColumnSpan(i5).setRowSpan(i6).setSelected(z3).setRowTitle(str).setColumnTitle(str2).build());
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static AccessibilityNodeInfoCompat m28411b(AccessibilityNodeInfo accessibilityNodeInfo, int i3, int i4) {
            return AccessibilityNodeInfoCompat.m28301h1(accessibilityNodeInfo.getChild(i3, i4));
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static String m28412c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        public static String m28413d(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        public static AccessibilityNodeInfo.ExtraRenderingInfo m28414e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        public static AccessibilityNodeInfoCompat m28415f(AccessibilityNodeInfo accessibilityNodeInfo, int i3) {
            return AccessibilityNodeInfoCompat.m28301h1(accessibilityNodeInfo.getParent(i3));
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        public static String m28416g(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        public static boolean m28417h(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        public static void m28418i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z2) {
            accessibilityNodeInfo.setTextSelectable(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        public static void m28419j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static AccessibilityNodeInfo.AccessibilityAction m28420a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static void m28421b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static CharSequence m28422c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        public static long m28423d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        public static boolean m28424e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        public static boolean m28425f(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        public static void m28426g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z2) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        public static void m28427h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        public static void m28428i(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        public static void m28429j(AccessibilityNodeInfo accessibilityNodeInfo, long j3) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j3));
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        public static void m28430k(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z2) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: l */
        public static void m28431l(AccessibilityNodeInfo accessibilityNodeInfo, boolean z2) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z2);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class CollectionInfoCompat {

        /* JADX INFO: renamed from: a */
        final Object f36156a;

        CollectionInfoCompat(Object obj) {
            this.f36156a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static CollectionInfoCompat m28432a(int i3, int i4, boolean z2) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i3, i4, z2));
        }

        /* JADX INFO: renamed from: b */
        public static CollectionInfoCompat m28433b(int i3, int i4, boolean z2, int i5) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i3, i4, z2, i5));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class CollectionItemInfoCompat {

        /* JADX INFO: renamed from: a */
        final Object f36157a;

        public static final class Builder {
        }

        CollectionItemInfoCompat(Object obj) {
            this.f36157a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static CollectionItemInfoCompat m28434a(int i3, int i4, int i5, int i6, boolean z2, boolean z3) {
            return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, i4, i5, i6, z2, z3));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class RangeInfoCompat {

        /* JADX INFO: renamed from: a */
        final Object f36158a;

        RangeInfoCompat(Object obj) {
            this.f36158a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static RangeInfoCompat m28435a(int i3, float f3, float f4, float f5) {
            return new RangeInfoCompat(AccessibilityNodeInfo.RangeInfo.obtain(i3, f3, f4, f5));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class TouchDelegateInfoCompat {
    }

    private AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f36105a = accessibilityNodeInfo;
    }

    public AccessibilityNodeInfoCompat(Object obj) {
        this.f36105a = (AccessibilityNodeInfo) obj;
    }

    /* JADX INFO: renamed from: A */
    private SparseArray m28290A(View view) {
        return (SparseArray) view.getTag(androidx.core.R.id.f34992W);
    }

    /* JADX INFO: renamed from: G */
    private boolean m28291G() {
        return !m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* JADX INFO: renamed from: H */
    private int m28292H(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i3)).get())) {
                    return sparseArray.keyAt(i3);
                }
            }
        }
        int i4 = f36104d;
        f36104d = i4 + 1;
        return i4;
    }

    /* JADX INFO: renamed from: a0 */
    public static AccessibilityNodeInfoCompat m28293a0() {
        return m28299g1(AccessibilityNodeInfo.obtain());
    }

    /* JADX INFO: renamed from: b0 */
    public static AccessibilityNodeInfoCompat m28294b0(View view) {
        return m28299g1(AccessibilityNodeInfo.obtain(view));
    }

    /* JADX INFO: renamed from: c0 */
    public static AccessibilityNodeInfoCompat m28295c0(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        return m28299g1(AccessibilityNodeInfo.obtain(accessibilityNodeInfoCompat.f36105a));
    }

    /* JADX INFO: renamed from: e */
    private void m28296e(ClickableSpan clickableSpan, Spanned spanned, int i3) {
        m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: g */
    private void m28297g() {
        this.f36105a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f36105a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f36105a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f36105a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    /* JADX INFO: renamed from: g0 */
    private void m28298g0(View view) {
        SparseArray sparseArrayM28290A = m28290A(view);
        if (sparseArrayM28290A != null) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < sparseArrayM28290A.size(); i3++) {
                if (((WeakReference) sparseArrayM28290A.valueAt(i3)).get() == null) {
                    arrayList.add(Integer.valueOf(i3));
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                sparseArrayM28290A.remove(((Integer) arrayList.get(i4)).intValue());
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    public static AccessibilityNodeInfoCompat m28299g1(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
    }

    /* JADX INFO: renamed from: h */
    private List m28300h(String str) {
        ArrayList<Integer> integerArrayList = this.f36105a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f36105a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: h1 */
    static AccessibilityNodeInfoCompat m28301h1(Object obj) {
        if (obj != null) {
            return new AccessibilityNodeInfoCompat(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    static String m28302j(int i3) {
        if (i3 == 1) {
            return "ACTION_FOCUS";
        }
        if (i3 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i3) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case C13781a.f101803n /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case Segment.SIZE /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i3) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i3) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i3) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m28303j0(int i3, boolean z2) {
        Bundle bundleM28393v = m28393v();
        if (bundleM28393v != null) {
            int i4 = bundleM28393v.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i3);
            if (!z2) {
                i3 = 0;
            }
            bundleM28393v.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i3 | i4);
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m28304l(int i3) {
        Bundle bundleM28393v = m28393v();
        return bundleM28393v != null && (bundleM28393v.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i3) == i3;
    }

    /* JADX INFO: renamed from: r */
    public static ClickableSpan[] m28305r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    private SparseArray m28306y(View view) {
        SparseArray sparseArrayM28290A = m28290A(view);
        if (sparseArrayM28290A != null) {
            return sparseArrayM28290A;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(androidx.core.R.id.f34992W, sparseArray);
        return sparseArray;
    }

    /* JADX INFO: renamed from: A0 */
    public void m28307A0(boolean z2) {
        this.f36105a.setFocused(z2);
    }

    /* JADX INFO: renamed from: B */
    public CharSequence m28308B() {
        return Build.VERSION.SDK_INT >= 30 ? Api30Impl.m28408b(this.f36105a) : this.f36105a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: B0 */
    public void m28309B0(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f36105a.setHeading(z2);
        } else {
            m28303j0(2, z2);
        }
    }

    /* JADX INFO: renamed from: C */
    public CharSequence m28310C() {
        if (!m28291G()) {
            return this.f36105a.getText();
        }
        List listM28300h = m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listM28300h2 = m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listM28300h3 = m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listM28300h4 = m28300h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f36105a.getText(), 0, this.f36105a.getText().length()));
        for (int i3 = 0; i3 < listM28300h.size(); i3++) {
            spannableString.setSpan(new AccessibilityClickableSpanCompat(((Integer) listM28300h4.get(i3)).intValue(), this, m28393v().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listM28300h.get(i3)).intValue(), ((Integer) listM28300h2.get(i3)).intValue(), ((Integer) listM28300h3.get(i3)).intValue());
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: C0 */
    public void m28311C0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f36105a.setHintText(charSequence);
        } else {
            this.f36105a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: D */
    public CharSequence m28312D() {
        return Build.VERSION.SDK_INT >= 28 ? this.f36105a.getTooltipText() : this.f36105a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    /* JADX INFO: renamed from: D0 */
    public void m28313D0(boolean z2) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f36105a.setImportantForAccessibility(z2);
        }
    }

    /* JADX INFO: renamed from: E */
    public String m28314E() {
        return Build.VERSION.SDK_INT >= 33 ? Api33Impl.m28416g(this.f36105a) : this.f36105a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    /* JADX INFO: renamed from: E0 */
    public void m28315E0(View view) {
        this.f36105a.setLabelFor(view);
    }

    /* JADX INFO: renamed from: F */
    public String m28316F() {
        return this.f36105a.getViewIdResourceName();
    }

    /* JADX INFO: renamed from: F0 */
    public void m28317F0(int i3) {
        this.f36105a.setLiveRegion(i3);
    }

    /* JADX INFO: renamed from: G0 */
    public void m28318G0(boolean z2) {
        this.f36105a.setLongClickable(z2);
    }

    /* JADX INFO: renamed from: H0 */
    public void m28319H0(int i3) {
        this.f36105a.setMaxTextLength(i3);
    }

    /* JADX INFO: renamed from: I */
    public boolean m28320I() {
        return Build.VERSION.SDK_INT >= 34 ? Api34Impl.m28425f(this.f36105a) : m28304l(64);
    }

    /* JADX INFO: renamed from: I0 */
    public void m28321I0(int i3) {
        this.f36105a.setMovementGranularities(i3);
    }

    /* JADX INFO: renamed from: J */
    public boolean m28322J() {
        return this.f36105a.isAccessibilityFocused();
    }

    /* JADX INFO: renamed from: J0 */
    public void m28323J0(CharSequence charSequence) {
        this.f36105a.setPackageName(charSequence);
    }

    /* JADX INFO: renamed from: K */
    public boolean m28324K() {
        return this.f36105a.isCheckable();
    }

    /* JADX INFO: renamed from: K0 */
    public void m28325K0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f36105a.setPaneTitle(charSequence);
        } else {
            this.f36105a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean m28326L() {
        return this.f36105a.isChecked();
    }

    /* JADX INFO: renamed from: L0 */
    public void m28327L0(View view) {
        this.f36106b = -1;
        this.f36105a.setParent(view);
    }

    /* JADX INFO: renamed from: M */
    public boolean m28328M() {
        return this.f36105a.isClickable();
    }

    /* JADX INFO: renamed from: M0 */
    public void m28329M0(View view, int i3) {
        this.f36106b = i3;
        this.f36105a.setParent(view, i3);
    }

    /* JADX INFO: renamed from: N */
    public boolean m28330N() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f36105a.isContextClickable();
        }
        return false;
    }

    /* JADX INFO: renamed from: N0 */
    public void m28331N0(boolean z2) {
        this.f36105a.setPassword(z2);
    }

    /* JADX INFO: renamed from: O */
    public boolean m28332O() {
        return this.f36105a.isEnabled();
    }

    /* JADX INFO: renamed from: O0 */
    public void m28333O0(RangeInfoCompat rangeInfoCompat) {
        this.f36105a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) rangeInfoCompat.f36158a);
    }

    /* JADX INFO: renamed from: P */
    public boolean m28334P() {
        return this.f36105a.isFocusable();
    }

    /* JADX INFO: renamed from: P0 */
    public void m28335P0(CharSequence charSequence) {
        this.f36105a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m28336Q() {
        return this.f36105a.isFocused();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m28337Q0(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f36105a.setScreenReaderFocusable(z2);
        } else {
            m28303j0(1, z2);
        }
    }

    /* JADX INFO: renamed from: R */
    public boolean m28338R() {
        return m28304l(67108864);
    }

    /* JADX INFO: renamed from: R0 */
    public void m28339R0(boolean z2) {
        this.f36105a.setScrollable(z2);
    }

    /* JADX INFO: renamed from: S */
    public boolean m28340S() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f36105a.isImportantForAccessibility();
        }
        return true;
    }

    /* JADX INFO: renamed from: S0 */
    public void m28341S0(boolean z2) {
        this.f36105a.setSelected(z2);
    }

    /* JADX INFO: renamed from: T */
    public boolean m28342T() {
        return this.f36105a.isLongClickable();
    }

    /* JADX INFO: renamed from: T0 */
    public void m28343T0(boolean z2) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f36105a.setShowingHintText(z2);
        } else {
            m28303j0(4, z2);
        }
    }

    /* JADX INFO: renamed from: U */
    public boolean m28344U() {
        return this.f36105a.isPassword();
    }

    /* JADX INFO: renamed from: U0 */
    public void m28345U0(View view) {
        this.f36107c = -1;
        this.f36105a.setSource(view);
    }

    /* JADX INFO: renamed from: V */
    public boolean m28346V() {
        return this.f36105a.isScrollable();
    }

    /* JADX INFO: renamed from: V0 */
    public void m28347V0(View view, int i3) {
        this.f36107c = i3;
        this.f36105a.setSource(view, i3);
    }

    /* JADX INFO: renamed from: W */
    public boolean m28348W() {
        return this.f36105a.isSelected();
    }

    /* JADX INFO: renamed from: W0 */
    public void m28349W0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.m28409c(this.f36105a, charSequence);
        } else {
            this.f36105a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: X */
    public boolean m28350X() {
        return Build.VERSION.SDK_INT >= 26 ? this.f36105a.isShowingHintText() : m28304l(4);
    }

    /* JADX INFO: renamed from: X0 */
    public void m28351X0(CharSequence charSequence) {
        this.f36105a.setText(charSequence);
    }

    /* JADX INFO: renamed from: Y */
    public boolean m28352Y() {
        return Build.VERSION.SDK_INT >= 33 ? Api33Impl.m28417h(this.f36105a) : m28304l(8388608);
    }

    /* JADX INFO: renamed from: Y0 */
    public void m28353Y0(int i3, int i4) {
        this.f36105a.setTextSelection(i3, i4);
    }

    /* JADX INFO: renamed from: Z */
    public boolean m28354Z() {
        return this.f36105a.isVisibleToUser();
    }

    /* JADX INFO: renamed from: Z0 */
    public void m28355Z0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f36105a.setTraversalAfter(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28356a(int i3) {
        this.f36105a.addAction(i3);
    }

    /* JADX INFO: renamed from: a1 */
    public void m28357a1(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f36105a.setTraversalAfter(view, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m28358b(AccessibilityActionCompat accessibilityActionCompat) {
        this.f36105a.addAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.f36152a);
    }

    /* JADX INFO: renamed from: b1 */
    public void m28359b1(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f36105a.setTraversalBefore(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m28360c(View view) {
        this.f36105a.addChild(view);
    }

    /* JADX INFO: renamed from: c1 */
    public void m28361c1(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f36105a.setTraversalBefore(view, i3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m28362d(View view, int i3) {
        this.f36105a.addChild(view, i3);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m28363d0(int i3, Bundle bundle) {
        return this.f36105a.performAction(i3, bundle);
    }

    /* JADX INFO: renamed from: d1 */
    public void m28364d1(String str) {
        this.f36105a.setViewIdResourceName(str);
    }

    /* JADX INFO: renamed from: e0 */
    public void m28365e0() {
    }

    /* JADX INFO: renamed from: e1 */
    public void m28366e1(boolean z2) {
        this.f36105a.setVisibleToUser(z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityNodeInfoCompat)) {
            return false;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f36105a;
        if (accessibilityNodeInfo == null) {
            if (accessibilityNodeInfoCompat.f36105a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(accessibilityNodeInfoCompat.f36105a)) {
            return false;
        }
        return this.f36107c == accessibilityNodeInfoCompat.f36107c && this.f36106b == accessibilityNodeInfoCompat.f36106b;
    }

    /* JADX INFO: renamed from: f */
    public void m28367f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            m28297g();
            m28298g0(view);
            ClickableSpan[] clickableSpanArrM28305r = m28305r(charSequence);
            if (clickableSpanArrM28305r == null || clickableSpanArrM28305r.length <= 0) {
                return;
            }
            m28393v().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", androidx.core.R.id.f34996a);
            SparseArray sparseArrayM28306y = m28306y(view);
            for (int i3 = 0; i3 < clickableSpanArrM28305r.length; i3++) {
                int iM28292H = m28292H(clickableSpanArrM28305r[i3], sparseArrayM28306y);
                sparseArrayM28306y.put(iM28292H, new WeakReference(clickableSpanArrM28305r[i3]));
                m28296e(clickableSpanArrM28305r[i3], (Spanned) charSequence, iM28292H);
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m28368f0(AccessibilityActionCompat accessibilityActionCompat) {
        return this.f36105a.removeAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.f36152a);
    }

    /* JADX INFO: renamed from: f1 */
    public AccessibilityNodeInfo m28369f1() {
        return this.f36105a;
    }

    /* JADX INFO: renamed from: h0 */
    public void m28370h0(boolean z2) {
        this.f36105a.setAccessibilityFocused(z2);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f36105a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public List m28371i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f36105a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new AccessibilityActionCompat(actionList.get(i3)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i0 */
    public void m28372i0(List list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f36105a.setAvailableExtraData(list);
        }
    }

    /* JADX INFO: renamed from: k */
    public int m28373k() {
        return this.f36105a.getActions();
    }

    /* JADX INFO: renamed from: k0 */
    public void m28374k0(Rect rect) {
        this.f36105a.setBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: l0 */
    public void m28375l0(Rect rect) {
        this.f36105a.setBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: m */
    public void m28376m(Rect rect) {
        this.f36105a.getBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: m0 */
    public void m28377m0(boolean z2) {
        this.f36105a.setCanOpenPopup(z2);
    }

    /* JADX INFO: renamed from: n */
    public void m28378n(Rect rect) {
        this.f36105a.getBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: n0 */
    public void m28379n0(boolean z2) {
        this.f36105a.setCheckable(z2);
    }

    /* JADX INFO: renamed from: o */
    public void m28380o(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            Api34Impl.m28421b(this.f36105a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f36105a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m28381o0(boolean z2) {
        this.f36105a.setChecked(z2);
    }

    /* JADX INFO: renamed from: p */
    public int m28382p() {
        return this.f36105a.getChildCount();
    }

    /* JADX INFO: renamed from: p0 */
    public void m28383p0(CharSequence charSequence) {
        this.f36105a.setClassName(charSequence);
    }

    /* JADX INFO: renamed from: q */
    public CharSequence m28384q() {
        return this.f36105a.getClassName();
    }

    /* JADX INFO: renamed from: q0 */
    public void m28385q0(boolean z2) {
        this.f36105a.setClickable(z2);
    }

    /* JADX INFO: renamed from: r0 */
    public void m28386r0(Object obj) {
        this.f36105a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((CollectionInfoCompat) obj).f36156a);
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m28387s() {
        return Build.VERSION.SDK_INT >= 34 ? Api34Impl.m28422c(this.f36105a) : this.f36105a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    /* JADX INFO: renamed from: s0 */
    public void m28388s0(Object obj) {
        this.f36105a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((CollectionItemInfoCompat) obj).f36157a);
    }

    /* JADX INFO: renamed from: t */
    public CharSequence m28389t() {
        return this.f36105a.getContentDescription();
    }

    /* JADX INFO: renamed from: t0 */
    public void m28390t0(CharSequence charSequence) {
        this.f36105a.setContentDescription(charSequence);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m28376m(rect);
        sb.append("; boundsInParent: " + rect);
        m28378n(rect);
        sb.append("; boundsInScreen: " + rect);
        m28380o(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(m28400z());
        sb.append("; className: ");
        sb.append(m28384q());
        sb.append("; text: ");
        sb.append(m28310C());
        sb.append("; error: ");
        sb.append(m28391u());
        sb.append("; maxTextLength: ");
        sb.append(m28395w());
        sb.append("; stateDescription: ");
        sb.append(m28308B());
        sb.append("; contentDescription: ");
        sb.append(m28389t());
        sb.append("; tooltipText: ");
        sb.append(m28312D());
        sb.append("; viewIdResName: ");
        sb.append(m28316F());
        sb.append("; uniqueId: ");
        sb.append(m28314E());
        sb.append("; checkable: ");
        sb.append(m28324K());
        sb.append("; checked: ");
        sb.append(m28326L());
        sb.append("; focusable: ");
        sb.append(m28334P());
        sb.append("; focused: ");
        sb.append(m28336Q());
        sb.append("; selected: ");
        sb.append(m28348W());
        sb.append("; clickable: ");
        sb.append(m28328M());
        sb.append("; longClickable: ");
        sb.append(m28342T());
        sb.append("; contextClickable: ");
        sb.append(m28330N());
        sb.append("; enabled: ");
        sb.append(m28332O());
        sb.append("; password: ");
        sb.append(m28344U());
        sb.append("; scrollable: " + m28346V());
        sb.append("; containerTitle: ");
        sb.append(m28387s());
        sb.append("; granularScrollingSupported: ");
        sb.append(m28338R());
        sb.append("; importantForAccessibility: ");
        sb.append(m28340S());
        sb.append("; visible: ");
        sb.append(m28354Z());
        sb.append("; isTextSelectable: ");
        sb.append(m28352Y());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(m28320I());
        sb.append("; [");
        List listM28371i = m28371i();
        for (int i3 = 0; i3 < listM28371i.size(); i3++) {
            AccessibilityActionCompat accessibilityActionCompat = (AccessibilityActionCompat) listM28371i.get(i3);
            String strM28302j = m28302j(accessibilityActionCompat.m28403b());
            if (strM28302j.equals("ACTION_UNKNOWN") && accessibilityActionCompat.m28404c() != null) {
                strM28302j = accessibilityActionCompat.m28404c().toString();
            }
            sb.append(strM28302j);
            if (i3 != listM28371i.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public CharSequence m28391u() {
        return this.f36105a.getError();
    }

    /* JADX INFO: renamed from: u0 */
    public void m28392u0(boolean z2) {
        this.f36105a.setContentInvalid(z2);
    }

    /* JADX INFO: renamed from: v */
    public Bundle m28393v() {
        return this.f36105a.getExtras();
    }

    /* JADX INFO: renamed from: v0 */
    public void m28394v0(boolean z2) {
        this.f36105a.setDismissable(z2);
    }

    /* JADX INFO: renamed from: w */
    public int m28395w() {
        return this.f36105a.getMaxTextLength();
    }

    /* JADX INFO: renamed from: w0 */
    public void m28396w0(boolean z2) {
        this.f36105a.setEditable(z2);
    }

    /* JADX INFO: renamed from: x */
    public int m28397x() {
        return this.f36105a.getMovementGranularities();
    }

    /* JADX INFO: renamed from: x0 */
    public void m28398x0(boolean z2) {
        this.f36105a.setEnabled(z2);
    }

    /* JADX INFO: renamed from: y0 */
    public void m28399y0(CharSequence charSequence) {
        this.f36105a.setError(charSequence);
    }

    /* JADX INFO: renamed from: z */
    public CharSequence m28400z() {
        return this.f36105a.getPackageName();
    }

    /* JADX INFO: renamed from: z0 */
    public void m28401z0(boolean z2) {
        this.f36105a.setFocusable(z2);
    }
}

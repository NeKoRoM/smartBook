package androidx.fragment.app.strictmode;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003<=>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0013H\u0007¢\u0006\u0004\b!\u0010\u0016J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010\u0018J\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J7\u0010-\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00062\u000e\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040*2\u000e\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0*H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104R\"\u0010;\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006?"}, m150671d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "c", "(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "", "previousFragmentId", "", "h", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "container", "i", "(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V", "expectedParentFragment", "", "containerId", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V", "m", "(Landroidx/fragment/app/Fragment;)V", "j", "", "isVisibleToUser", "o", "(Landroidx/fragment/app/Fragment;Z)V", "violatingFragment", "targetFragment", "requestCode", C13832nb.f102296q, "l", CampaignEx.JSON_KEY_AD_K, TtmlNode.TAG_P, "Landroidx/fragment/app/strictmode/Violation;", "violation", "g", "(Landroidx/fragment/app/strictmode/Violation;)V", "policy", "Ljava/lang/Class;", "fragmentClass", "violationClass", "s", "(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Ljava/lang/Class;Ljava/lang/Class;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Landroidx/fragment/app/strictmode/Violation;)V", "Ljava/lang/Runnable;", "runnable", "r", "(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "getDefaultPolicy", "()Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "setDefaultPolicy", "(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;)V", "defaultPolicy", "Flag", "OnViolationListener", "Policy", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FragmentStrictMode {

    /* JADX INFO: renamed from: a */
    public static final FragmentStrictMode f38016a = new FragmentStrictMode();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Policy defaultPolicy = Policy.f38029e;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m150671d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum Flag {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", "", "Landroidx/fragment/app/strictmode/Violation;", "violation", "", "a", "(Landroidx/fragment/app/strictmode/Violation;)V", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface OnViolationListener {
        /* JADX INFO: renamed from: a */
        void m31253a(Violation violation);
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bBC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t0\u0007¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R4\u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001c"}, m150671d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "", "", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "flags", "Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "", "", "Ljava/lang/Class;", "Landroidx/fragment/app/strictmode/Violation;", "allowedViolations", "<init>", "(Ljava/util/Set;Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;Ljava/util/Map;)V", "a", "Ljava/util/Set;", "()Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", "()Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "mAllowedViolations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Builder", "Companion", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Policy {

        /* JADX INFO: renamed from: e */
        public static final Policy f38029e = new Policy(SetsKt.m151242e(), null, MapsKt.m151206k());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Set flags;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final OnViolationListener listener;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Map mAllowedViolations;

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy$Builder;", "", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Builder {
        }

        public Policy(Set flags, OnViolationListener onViolationListener, Map allowedViolations) {
            Intrinsics.m151744j(flags, "flags");
            Intrinsics.m151744j(allowedViolations, "allowedViolations");
            this.flags = flags;
            this.listener = onViolationListener;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : allowedViolations.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.mAllowedViolations = linkedHashMap;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Set getFlags() {
            return this.flags;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final OnViolationListener getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Map getMAllowedViolations() {
            return this.mAllowedViolations;
        }
    }

    private FragmentStrictMode() {
    }

    /* JADX INFO: renamed from: c */
    private final Policy m31235c(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                Intrinsics.m151743i(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.m30964I0() != null) {
                    Policy policyM30964I0 = parentFragmentManager.m30964I0();
                    Intrinsics.m151741g(policyM30964I0);
                    return policyM30964I0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return defaultPolicy;
    }

    /* JADX INFO: renamed from: d */
    private final void m31236d(final Policy policy, final Violation violation) {
        Fragment fragmentM31257a = violation.getFragment();
        final String name = fragmentM31257a.getClass().getName();
        if (policy.getFlags().contains(Flag.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, violation);
        }
        if (policy.getListener() != null) {
            m31250r(fragmentM31257a, new Runnable() { // from class: h.a
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.m31237e(policy, violation);
                }
            });
        }
        if (policy.getFlags().contains(Flag.PENALTY_DEATH)) {
            m31250r(fragmentM31257a, new Runnable() { // from class: h.b
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.m31238f(name, violation);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m31237e(Policy policy, Violation violation) {
        Intrinsics.m151744j(policy, "$policy");
        Intrinsics.m151744j(violation, "$violation");
        policy.getListener().m31253a(violation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m31238f(String str, Violation violation) {
        Intrinsics.m151744j(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    /* JADX INFO: renamed from: g */
    private final void m31239g(Violation violation) {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + violation.getFragment().getClass().getName(), violation);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m31240h(Fragment fragment, String previousFragmentId) {
        Intrinsics.m151744j(fragment, "fragment");
        Intrinsics.m151744j(previousFragmentId, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, previousFragmentId);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(fragmentReuseViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_FRAGMENT_REUSE) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), fragmentReuseViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, fragmentReuseViolation);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m31241i(Fragment fragment, ViewGroup container) {
        Intrinsics.m151744j(fragment, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, container);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(fragmentTagUsageViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_FRAGMENT_TAG_USAGE) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), fragmentTagUsageViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, fragmentTagUsageViolation);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m31242j(Fragment fragment) {
        Intrinsics.m151744j(fragment, "fragment");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(getRetainInstanceUsageViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_RETAIN_INSTANCE_USAGE) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), getRetainInstanceUsageViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, getRetainInstanceUsageViolation);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m31243k(Fragment fragment) {
        Intrinsics.m151744j(fragment, "fragment");
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(getTargetFragmentRequestCodeUsageViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), getTargetFragmentRequestCodeUsageViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m31244l(Fragment fragment) {
        Intrinsics.m151744j(fragment, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(getTargetFragmentUsageViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), getTargetFragmentUsageViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, getTargetFragmentUsageViolation);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m31245m(Fragment fragment) {
        Intrinsics.m151744j(fragment, "fragment");
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(setRetainInstanceUsageViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_RETAIN_INSTANCE_USAGE) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), setRetainInstanceUsageViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, setRetainInstanceUsageViolation);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m31246n(Fragment violatingFragment, Fragment targetFragment, int requestCode) {
        Intrinsics.m151744j(violatingFragment, "violatingFragment");
        Intrinsics.m151744j(targetFragment, "targetFragment");
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(violatingFragment, targetFragment, requestCode);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(setTargetFragmentUsageViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(violatingFragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.m31251s(policyM31235c, violatingFragment.getClass(), setTargetFragmentUsageViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, setTargetFragmentUsageViolation);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m31247o(Fragment fragment, boolean isVisibleToUser) {
        Intrinsics.m151744j(fragment, "fragment");
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(fragment, isVisibleToUser);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(setUserVisibleHintViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_SET_USER_VISIBLE_HINT) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), setUserVisibleHintViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, setUserVisibleHintViolation);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m31248p(Fragment fragment, ViewGroup container) {
        Intrinsics.m151744j(fragment, "fragment");
        Intrinsics.m151744j(container, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, container);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(wrongFragmentContainerViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), wrongFragmentContainerViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, wrongFragmentContainerViolation);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m31249q(Fragment fragment, Fragment expectedParentFragment, int containerId) {
        Intrinsics.m151744j(fragment, "fragment");
        Intrinsics.m151744j(expectedParentFragment, "expectedParentFragment");
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment, expectedParentFragment, containerId);
        FragmentStrictMode fragmentStrictMode = f38016a;
        fragmentStrictMode.m31239g(wrongNestedHierarchyViolation);
        Policy policyM31235c = fragmentStrictMode.m31235c(fragment);
        if (policyM31235c.getFlags().contains(Flag.DETECT_WRONG_NESTED_HIERARCHY) && fragmentStrictMode.m31251s(policyM31235c, fragment.getClass(), wrongNestedHierarchyViolation.getClass())) {
            fragmentStrictMode.m31236d(policyM31235c, wrongNestedHierarchyViolation);
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m31250r(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerM30870g = fragment.getParentFragmentManager().m30946C0().m30870g();
        Intrinsics.m151743i(handlerM30870g, "fragment.parentFragmentManager.host.handler");
        if (Intrinsics.m151739e(handlerM30870g.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerM30870g.post(runnable);
        }
    }

    /* JADX INFO: renamed from: s */
    private final boolean m31251s(Policy policy, Class fragmentClass, Class violationClass) {
        Set set = (Set) policy.getMAllowedViolations().get(fragmentClass.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.m151739e(violationClass.getSuperclass(), Violation.class) || !CollectionsKt.m151126j0(set, violationClass.getSuperclass())) {
            return !set.contains(violationClass);
        }
        return false;
    }
}

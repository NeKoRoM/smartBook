package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.internal.ToolbarUtils;

/* JADX INFO: loaded from: classes11.dex */
@ExperimentalBadgeUtils
public class BadgeUtils {

    /* JADX INFO: renamed from: a */
    public static final boolean f82352a = false;

    /* JADX INFO: renamed from: com.google.android.material.badge.BadgeUtils$1 */
    class RunnableC104191 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Toolbar f82353b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f82354c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ BadgeDrawable f82355d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ FrameLayout f82356f;

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuItemView actionMenuItemViewM77020a = ToolbarUtils.m77020a(this.f82353b, this.f82354c);
            if (actionMenuItemViewM77020a != null) {
                BadgeUtils.m75048h(this.f82355d, this.f82353b.getResources());
                BadgeUtils.m75043c(this.f82355d, actionMenuItemViewM77020a, this.f82356f);
                BadgeUtils.m75042b(this.f82355d, actionMenuItemViewM77020a);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.badge.BadgeUtils$4 */
    /* JADX INFO: loaded from: classes.dex */
    class C104224 extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo20895g(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m28390t0(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m75042b(final BadgeDrawable badgeDrawable, View view) {
        if (Build.VERSION.SDK_INT < 29 || !ViewCompat.m27898T(view)) {
            ViewCompat.m27958w0(view, new AccessibilityDelegateCompat() { // from class: com.google.android.material.badge.BadgeUtils.3
                @Override // androidx.core.view.AccessibilityDelegateCompat
                /* JADX INFO: renamed from: g */
                public void mo20895g(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.mo20895g(view2, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.m28390t0(badgeDrawable.m74934i());
                }
            });
        } else {
            ViewCompat.m27958w0(view, new AccessibilityDelegateCompat(view.getAccessibilityDelegate()) { // from class: com.google.android.material.badge.BadgeUtils.2
                @Override // androidx.core.view.AccessibilityDelegateCompat
                /* JADX INFO: renamed from: g */
                public void mo20895g(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.mo20895g(view2, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.m28390t0(badgeDrawable.m74934i());
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m75043c(BadgeDrawable badgeDrawable, View view, FrameLayout frameLayout) {
        m75047g(badgeDrawable, view, frameLayout);
        if (badgeDrawable.m74935j() != null) {
            badgeDrawable.m74935j().setForeground(badgeDrawable);
        } else {
            if (f82352a) {
                throw new IllegalArgumentException("Trying to reference null customBadgeParent");
            }
            view.getOverlay().add(badgeDrawable);
        }
    }

    /* JADX INFO: renamed from: d */
    public static SparseArray m75044d(Context context, ParcelableSparseArray parcelableSparseArray) {
        SparseArray sparseArray = new SparseArray(parcelableSparseArray.size());
        for (int i3 = 0; i3 < parcelableSparseArray.size(); i3++) {
            int iKeyAt = parcelableSparseArray.keyAt(i3);
            BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i3);
            sparseArray.put(iKeyAt, state != null ? BadgeDrawable.m74914e(context, state) : null);
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: e */
    public static ParcelableSparseArray m75045e(SparseArray sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            BadgeDrawable badgeDrawable = (BadgeDrawable) sparseArray.valueAt(i3);
            parcelableSparseArray.put(iKeyAt, badgeDrawable != null ? badgeDrawable.m74940t() : null);
        }
        return parcelableSparseArray;
    }

    /* JADX INFO: renamed from: f */
    public static void m75046f(BadgeDrawable badgeDrawable, View view) {
        if (badgeDrawable == null) {
            return;
        }
        if (f82352a || badgeDrawable.m74935j() != null) {
            badgeDrawable.m74935j().setForeground(null);
        } else {
            view.getOverlay().remove(badgeDrawable);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m75047g(BadgeDrawable badgeDrawable, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        badgeDrawable.setBounds(rect);
        badgeDrawable.m74932S(view, frameLayout);
    }

    /* JADX INFO: renamed from: h */
    static void m75048h(BadgeDrawable badgeDrawable, Resources resources) {
        badgeDrawable.m74930O(resources.getDimensionPixelOffset(R.dimen.f81362j0));
        badgeDrawable.m74931P(resources.getDimensionPixelOffset(R.dimen.f81364k0));
    }

    /* JADX INFO: renamed from: i */
    public static void m75049i(Rect rect, float f3, float f4, float f5, float f6) {
        rect.set((int) (f3 - f5), (int) (f4 - f6), (int) (f3 + f5), (int) (f4 + f6));
    }
}

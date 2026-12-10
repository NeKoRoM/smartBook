package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class ToolbarUtils {

    /* JADX INFO: renamed from: a */
    private static final Comparator f83772a = new Comparator<View>() { // from class: com.google.android.material.internal.ToolbarUtils.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            return view.getTop() - view2.getTop();
        }
    };

    /* JADX INFO: renamed from: a */
    public static ActionMenuItemView m77020a(Toolbar toolbar, int i3) {
        ActionMenuView actionMenuViewM77021b = m77021b(toolbar);
        if (actionMenuViewM77021b == null) {
            return null;
        }
        for (int i4 = 0; i4 < actionMenuViewM77021b.getChildCount(); i4++) {
            View childAt = actionMenuViewM77021b.getChildAt(i4);
            if (childAt instanceof ActionMenuItemView) {
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) childAt;
                if (actionMenuItemView.getItemData().getItemId() == i3) {
                    return actionMenuItemView;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ActionMenuView m77021b(Toolbar toolbar) {
        for (int i3 = 0; i3 < toolbar.getChildCount(); i3++) {
            View childAt = toolbar.getChildAt(i3);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static ImageView m77022c(Toolbar toolbar, Drawable drawable) {
        ImageView imageView;
        Drawable drawable2;
        if (drawable == null) {
            return null;
        }
        for (int i3 = 0; i3 < toolbar.getChildCount(); i3++) {
            View childAt = toolbar.getChildAt(i3);
            if ((childAt instanceof ImageView) && (drawable2 = (imageView = (ImageView) childAt).getDrawable()) != null && drawable2.getConstantState() != null && drawable2.getConstantState().equals(drawable.getConstantState())) {
                return imageView;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static ImageView m77023d(Toolbar toolbar) {
        return m77022c(toolbar, toolbar.getLogo());
    }

    /* JADX INFO: renamed from: e */
    public static ImageButton m77024e(Toolbar toolbar) {
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return null;
        }
        for (int i3 = 0; i3 < toolbar.getChildCount(); i3++) {
            View childAt = toolbar.getChildAt(i3);
            if (childAt instanceof ImageButton) {
                ImageButton imageButton = (ImageButton) childAt;
                if (imageButton.getDrawable() == navigationIcon) {
                    return imageButton;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static TextView m77025f(Toolbar toolbar) {
        List listM77026g = m77026g(toolbar, toolbar.getSubtitle());
        if (listM77026g.isEmpty()) {
            return null;
        }
        return (TextView) Collections.max(listM77026g, f83772a);
    }

    /* JADX INFO: renamed from: g */
    private static List m77026g(Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < toolbar.getChildCount(); i3++) {
            View childAt = toolbar.getChildAt(i3);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static TextView m77027h(Toolbar toolbar) {
        List listM77026g = m77026g(toolbar, toolbar.getTitle());
        if (listM77026g.isEmpty()) {
            return null;
        }
        return (TextView) Collections.min(listM77026g, f83772a);
    }
}

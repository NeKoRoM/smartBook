package com.google.android.material.color;

import android.app.Activity;

/* JADX INFO: loaded from: classes14.dex */
public class DynamicColorsOptions {

    /* JADX INFO: renamed from: e */
    private static final DynamicColors.Precondition f82967e = new DynamicColors.Precondition() { // from class: com.google.android.material.color.DynamicColorsOptions.1
        @Override // com.google.android.material.color.DynamicColors.Precondition
        /* JADX INFO: renamed from: a */
        public boolean mo75892a(Activity activity, int i3) {
            return true;
        }
    };

    /* JADX INFO: renamed from: f */
    private static final DynamicColors.OnAppliedCallback f82968f = new DynamicColors.OnAppliedCallback() { // from class: com.google.android.material.color.DynamicColorsOptions.2
        @Override // com.google.android.material.color.DynamicColors.OnAppliedCallback
        /* JADX INFO: renamed from: a */
        public void mo75891a(Activity activity) {
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f82969a;

    /* JADX INFO: renamed from: b */
    private final DynamicColors.Precondition f82970b;

    /* JADX INFO: renamed from: c */
    private final DynamicColors.OnAppliedCallback f82971c;

    /* JADX INFO: renamed from: d */
    private Integer f82972d;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {
    }

    /* JADX INFO: renamed from: a */
    public Integer m75893a() {
        return this.f82972d;
    }

    /* JADX INFO: renamed from: b */
    public DynamicColors.OnAppliedCallback m75894b() {
        return this.f82971c;
    }

    /* JADX INFO: renamed from: c */
    public DynamicColors.Precondition m75895c() {
        return this.f82970b;
    }

    /* JADX INFO: renamed from: d */
    public int m75896d() {
        return this.f82969a;
    }
}

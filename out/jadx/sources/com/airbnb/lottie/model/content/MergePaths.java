package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.MergePathsContent;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.Logger;

/* JADX INFO: loaded from: classes14.dex */
public class MergePaths implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51454a;

    /* JADX INFO: renamed from: b */
    private final MergePathsMode f51455b;

    /* JADX INFO: renamed from: c */
    private final boolean f51456c;

    /* JADX INFO: loaded from: classes10.dex */
    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* JADX INFO: renamed from: a */
        public static MergePathsMode m43997a(int i3) {
            if (i3 == 1) {
                return MERGE;
            }
            if (i3 == 2) {
                return ADD;
            }
            if (i3 == 3) {
                return SUBTRACT;
            }
            if (i3 != 4) {
                return i3 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z2) {
        this.f51454a = str;
        this.f51455b = mergePathsMode;
        this.f51456c = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        if (lottieDrawable.m43758z()) {
            return new MergePathsContent(this);
        }
        Logger.m44309c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public MergePathsMode m43994b() {
        return this.f51455b;
    }

    /* JADX INFO: renamed from: c */
    public String m43995c() {
        return this.f51454a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m43996d() {
        return this.f51456c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f51455b + '}';
    }
}

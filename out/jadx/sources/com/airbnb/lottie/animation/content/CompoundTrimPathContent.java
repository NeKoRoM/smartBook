package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CompoundTrimPathContent {

    /* JADX INFO: renamed from: a */
    private final List f51127a = new ArrayList();

    /* JADX INFO: renamed from: a */
    void m43804a(TrimPathContent trimPathContent) {
        this.f51127a.add(trimPathContent);
    }

    /* JADX INFO: renamed from: b */
    public void m43805b(Path path) {
        for (int size = this.f51127a.size() - 1; size >= 0; size--) {
            Utils.m44347b(path, (TrimPathContent) this.f51127a.get(size));
        }
    }
}

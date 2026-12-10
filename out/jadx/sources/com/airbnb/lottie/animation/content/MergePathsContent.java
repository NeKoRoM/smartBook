package com.airbnb.lottie.animation.content;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(19)
public class MergePathsContent implements PathContent, GreedyContent {

    /* JADX INFO: renamed from: d */
    private final String f51195d;

    /* JADX INFO: renamed from: f */
    private final MergePaths f51197f;

    /* JADX INFO: renamed from: a */
    private final Path f51192a = new Path();

    /* JADX INFO: renamed from: b */
    private final Path f51193b = new Path();

    /* JADX INFO: renamed from: c */
    private final Path f51194c = new Path();

    /* JADX INFO: renamed from: e */
    private final List f51196e = new ArrayList();

    /* JADX INFO: renamed from: com.airbnb.lottie.animation.content.MergePathsContent$1 */
    static /* synthetic */ class C38411 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51198a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f51198a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51198a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51198a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f51198a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f51198a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MergePathsContent(MergePaths mergePaths) {
        this.f51195d = mergePaths.m43995c();
        this.f51197f = mergePaths;
    }

    /* JADX INFO: renamed from: d */
    private void m43822d() {
        for (int i3 = 0; i3 < this.f51196e.size(); i3++) {
            this.f51194c.addPath(((PathContent) this.f51196e.get(i3)).mo43809F());
        }
    }

    /* JADX INFO: renamed from: g */
    private void m43823g(Path.Op op) {
        this.f51193b.reset();
        this.f51192a.reset();
        for (int size = this.f51196e.size() - 1; size >= 1; size--) {
            PathContent pathContent = (PathContent) this.f51196e.get(size);
            if (pathContent instanceof ContentGroup) {
                ContentGroup contentGroup = (ContentGroup) pathContent;
                List listM43810j = contentGroup.m43810j();
                for (int size2 = listM43810j.size() - 1; size2 >= 0; size2--) {
                    Path pathMo43809F = ((PathContent) listM43810j.get(size2)).mo43809F();
                    pathMo43809F.transform(contentGroup.m43811k());
                    this.f51193b.addPath(pathMo43809F);
                }
            } else {
                this.f51193b.addPath(pathContent.mo43809F());
            }
        }
        PathContent pathContent2 = (PathContent) this.f51196e.get(0);
        if (pathContent2 instanceof ContentGroup) {
            ContentGroup contentGroup2 = (ContentGroup) pathContent2;
            List listM43810j2 = contentGroup2.m43810j();
            for (int i3 = 0; i3 < listM43810j2.size(); i3++) {
                Path pathMo43809F2 = ((PathContent) listM43810j2.get(i3)).mo43809F();
                pathMo43809F2.transform(contentGroup2.m43811k());
                this.f51192a.addPath(pathMo43809F2);
            }
        } else {
            this.f51192a.set(pathContent2.mo43809F());
        }
        this.f51194c.op(this.f51192a, this.f51193b, op);
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    /* JADX INFO: renamed from: F */
    public Path mo43809F() {
        this.f51194c.reset();
        if (this.f51197f.m43996d()) {
            return this.f51194c;
        }
        int i3 = C38411.f51198a[this.f51197f.m43994b().ordinal()];
        if (i3 == 1) {
            m43822d();
        } else if (i3 == 2) {
            m43823g(Path.Op.UNION);
        } else if (i3 == 3) {
            m43823g(Path.Op.REVERSE_DIFFERENCE);
        } else if (i3 == 4) {
            m43823g(Path.Op.INTERSECT);
        } else if (i3 == 5) {
            m43823g(Path.Op.XOR);
        }
        return this.f51194c;
    }

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    /* JADX INFO: renamed from: b */
    public void mo43821b(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            Content content = (Content) listIterator.previous();
            if (content instanceof PathContent) {
                this.f51196e.add((PathContent) content);
                listIterator.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        for (int i3 = 0; i3 < this.f51196e.size(); i3++) {
            ((PathContent) this.f51196e.get(i3)).mo43799e(list, list2);
        }
    }
}

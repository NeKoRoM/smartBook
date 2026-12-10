package com.yandex.div.core.view2.animations;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/ViewComparator;", "", "<init>", "()V", "Landroid/view/View;", "other", "", "a", "(Landroid/view/View;Landroid/view/View;)Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ViewComparator {

    /* JADX INFO: renamed from: a */
    public static final ViewComparator f132792a = new ViewComparator();

    private ViewComparator() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m121288a(View view, View other) {
        Object obj;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(other, "other");
        if (!Intrinsics.m151739e(view.getClass(), other.getClass())) {
            return false;
        }
        if (!(view instanceof ViewGroup) || !(other instanceof ViewGroup)) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ViewGroup viewGroup2 = (ViewGroup) other;
        if (viewGroup.getChildCount() != viewGroup2.getChildCount()) {
            return false;
        }
        Iterator f180295a = SequencesKt.m157796D(SequencesKt.m157810R(ViewGroupKt.m28099b(viewGroup), ViewGroupKt.m28099b(viewGroup2)), new Function1<Pair<? extends View, ? extends View>, Boolean>() { // from class: com.yandex.div.core.view2.animations.ViewComparator$structureEquals$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Pair it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(ViewComparator.f132792a.m121288a((View) it.m150681e(), (View) it.m150682f()));
            }
        }).getF180295a();
        if (f180295a.hasNext()) {
            Object next = f180295a.next();
            while (f180295a.hasNext()) {
                next = Boolean.valueOf(((Boolean) next).booleanValue() && ((Boolean) f180295a.next()).booleanValue());
            }
            obj = next;
        } else {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}

package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.value.Keyframe;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class BaseAnimatableValue<V, O> implements AnimatableValue<V, O> {

    /* JADX INFO: renamed from: a */
    final List f51410a;

    BaseAnimatableValue(List list) {
        this.f51410a = list;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo43943l() {
        if (this.f51410a.isEmpty()) {
            return true;
        }
        return this.f51410a.size() == 1 && ((Keyframe) this.f51410a.get(0)).m44373h();
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List mo43945n() {
        return this.f51410a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f51410a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f51410a.toArray()));
        }
        return sb.toString();
    }
}

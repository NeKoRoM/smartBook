package androidx.work.impl;

import androidx.annotation.RestrictTo;
import androidx.p504lifecycle.MutableLiveData;
import androidx.work.Operation;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public class OperationImpl implements Operation {

    /* JADX INFO: renamed from: c */
    private final MutableLiveData f48822c = new MutableLiveData();

    /* JADX INFO: renamed from: d */
    private final SettableFuture f48823d = SettableFuture.m42539s();

    public OperationImpl() {
        m41983b(Operation.f48740b);
    }

    @Override // androidx.work.Operation
    /* JADX INFO: renamed from: a */
    public ListenableFuture mo41924a() {
        return this.f48823d;
    }

    /* JADX INFO: renamed from: b */
    public void m41983b(Operation.State state) {
        this.f48822c.mo31382m(state);
        if (state instanceof Operation.State.SUCCESS) {
            this.f48823d.mo42528o((Operation.State.SUCCESS) state);
        } else if (state instanceof Operation.State.FAILURE) {
            this.f48823d.mo42529p(((Operation.State.FAILURE) state).m41925a());
        }
    }
}

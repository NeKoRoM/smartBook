package com.kursx.smartbook.settings.advanced;

import com.kursx.smartbook.p211db.NewDBImport;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.ImportBackupInteractor$importDB$2$resultKnownWords$1", m151441f = "ImportBackupInteractor.kt", m151442l = {116}, m151443m = "invokeSuspend")
final class ImportBackupInteractor$importDB$2$resultKnownWords$1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f115875l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NewDBImport f115876m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ImportBackupInteractor f115877n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImportBackupInteractor$importDB$2$resultKnownWords$1(NewDBImport newDBImport, ImportBackupInteractor importBackupInteractor, Continuation continuation) {
        super(1, continuation);
        this.f115876m = newDBImport;
        this.f115877n = importBackupInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ImportBackupInteractor$importDB$2$resultKnownWords$1(this.f115876m, this.f115877n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((ImportBackupInteractor$importDB$2$resultKnownWords$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115875l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NewDBImport newDBImport = this.f115876m;
            String strM104959v = this.f115877n.prefs.m104959v();
            this.f115875l = 1;
            obj = newDBImport.m101366g(strM104959v, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}

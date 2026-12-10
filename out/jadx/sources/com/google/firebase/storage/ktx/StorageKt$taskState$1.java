package com.google.firebase.storage.ktx;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.storage.C12243a;
import com.google.firebase.storage.C12244b;
import com.google.firebase.storage.StorageTask;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/google/firebase/storage/ktx/TaskState;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.storage.ktx.StorageKt$taskState$1", m151441f = "Storage.kt", m151442l = {352}, m151443m = "invokeSuspend")
final class StorageKt$taskState$1 extends SuspendLambda implements Function2<ProducerScope<? super TaskState<StorageTask<Object>.SnapshotBase>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f92558l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f92559m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ StorageTask f92560n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StorageKt$taskState$1(StorageTask storageTask, Continuation continuation) {
        super(2, continuation);
        this.f92560n = storageTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m87018i(ProducerScope producerScope, Task task) {
        if (task.isSuccessful()) {
            SendChannel.DefaultImpls.m158990a(producerScope, null, 1, null);
        } else {
            CoroutineScopeKt.m158409c(producerScope, "Error getting the TaskState", task.getException());
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StorageKt$taskState$1 storageKt$taskState$1 = new StorageKt$taskState$1(this.f92560n, continuation);
        storageKt$taskState$1.f92559m = obj;
        return storageKt$taskState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((StorageKt$taskState$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f92558l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final ProducerScope producerScope = (ProducerScope) this.f92559m;
            final C12243a c12243a = new C12243a(producerScope);
            final C12244b c12244b = new C12244b(producerScope);
            final OnCompleteListener onCompleteListener = new OnCompleteListener() { // from class: com.google.firebase.storage.ktx.a
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    StorageKt$taskState$1.m87018i(producerScope, task);
                }
            };
            this.f92560n.m86954n(c12243a);
            this.f92560n.m86953m(c12244b);
            this.f92560n.addOnCompleteListener(onCompleteListener);
            final StorageTask storageTask = this.f92560n;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.google.firebase.storage.ktx.StorageKt$taskState$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168364invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168364invoke() {
                    storageTask.m86940M(c12243a);
                    storageTask.m86939L(c12244b);
                    storageTask.m86938K(onCompleteListener);
                }
            };
            this.f92558l = 1;
            if (ProduceKt.m158981a(producerScope, function0, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}

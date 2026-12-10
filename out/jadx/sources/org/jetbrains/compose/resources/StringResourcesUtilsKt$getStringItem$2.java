package org.jetbrains.compose.resources;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Lorg/jetbrains/compose/resources/StringItem;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.StringResourcesUtilsKt$getStringItem$2", m151441f = "StringResourcesUtils.kt", m151442l = {30}, m151443m = "invokeSuspend")
final class StringResourcesUtilsKt$getStringItem$2 extends SuspendLambda implements Function1<Continuation<? super StringItem>, Object> {

    /* JADX INFO: renamed from: l */
    int f186187l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ResourceReader f186188m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ResourceItem f186189n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StringResourcesUtilsKt$getStringItem$2(ResourceReader resourceReader, ResourceItem resourceItem, Continuation continuation) {
        super(1, continuation);
        this.f186188m = resourceReader;
        this.f186189n = resourceItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new StringResourcesUtilsKt$getStringItem$2(this.f186188m, this.f186189n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((StringResourcesUtilsKt$getStringItem$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186187l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ResourceReader resourceReader = this.f186188m;
            String path = this.f186189n.getPath();
            long offset = this.f186189n.getOffset();
            long size = this.f186189n.getSize();
            this.f186187l = 1;
            obj = resourceReader.mo163685a(path, offset, size, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        List listN0 = StringsKt.m157994N0(StringsKt.m157977w((byte[]) obj), new char[]{'|'}, false, 0, 6, null);
        String str = (String) CollectionsKt.m151148u0(listN0);
        String str2 = (String) CollectionsKt.m151093G0(listN0);
        if (Intrinsics.m151739e(str, "plurals")) {
            return StringResourcesUtilsKt.m163723e(str2);
        }
        return Intrinsics.m151739e(str, "string-array") ? StringResourcesUtilsKt.m163722d(str2) : StringResourcesUtilsKt.m163724f(str2);
    }
}

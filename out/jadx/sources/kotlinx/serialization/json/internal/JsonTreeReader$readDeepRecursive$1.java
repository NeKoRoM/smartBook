package kotlinx.serialization.json.internal;

import io.appmetrica.analytics.BuildConfig;
import kotlin.DeepRecursiveScope;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonElement;", "Lkotlin/DeepRecursiveScope;", "", "it"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", m151441f = "JsonTreeReader.kt", m151442l = {BuildConfig.API_LEVEL}, m151443m = "invokeSuspend")
final class JsonTreeReader$readDeepRecursive$1 extends RestrictedSuspendLambda implements Function3<DeepRecursiveScope<Unit, JsonElement>, Unit, Continuation<? super JsonElement>, Object> {

    /* JADX INFO: renamed from: l */
    int f182984l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f182985m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ JsonTreeReader f182986n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JsonTreeReader$readDeepRecursive$1(JsonTreeReader jsonTreeReader, Continuation continuation) {
        super(3, continuation);
        this.f182986n = jsonTreeReader;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(DeepRecursiveScope deepRecursiveScope, Unit unit, Continuation continuation) {
        JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$1 = new JsonTreeReader$readDeepRecursive$1(this.f182986n, continuation);
        jsonTreeReader$readDeepRecursive$1.f182985m = deepRecursiveScope;
        return jsonTreeReader$readDeepRecursive$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f182984l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            DeepRecursiveScope deepRecursiveScope = (DeepRecursiveScope) this.f182985m;
            byte bMo160498H = this.f182986n.lexer.mo160498H();
            if (bMo160498H == 1) {
                return this.f182986n.m160695j(true);
            }
            if (bMo160498H == 0) {
                return this.f182986n.m160695j(false);
            }
            if (bMo160498H != 6) {
                if (bMo160498H == 8) {
                    return this.f182986n.m160691f();
                }
                JsonReader.m160490x(this.f182986n.lexer, "Can't begin reading element, unexpected token", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            JsonTreeReader jsonTreeReader = this.f182986n;
            this.f182984l = 1;
            obj = jsonTreeReader.m160693h(deepRecursiveScope, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return (JsonElement) obj;
    }
}

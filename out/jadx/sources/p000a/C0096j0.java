package p000a;

import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.j0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0096j0 {

    /* JADX INFO: renamed from: a.j0$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final ContentResponse f552a;

        /* JADX INFO: renamed from: b */
        public final AbstractC0172q6 f553b;

        public a(ContentResponse contentResponse, AbstractC0172q6 abstractC0172q6) {
            this.f552a = contentResponse;
            this.f553b = abstractC0172q6;
        }

        public /* synthetic */ a(ContentResponse contentResponse, AbstractC0172q6 abstractC0172q6, int i3) {
            this((i3 & 1) != 0 ? null : contentResponse, (i3 & 2) != 0 ? null : abstractC0172q6);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f552a, aVar.f552a) && Intrinsics.m151739e(this.f553b, aVar.f553b);
        }

        public final int hashCode() {
            ContentResponse contentResponse = this.f552a;
            int iHashCode = (contentResponse == null ? 0 : contentResponse.hashCode()) * 31;
            AbstractC0172q6 abstractC0172q6 = this.f553b;
            return iHashCode + (abstractC0172q6 != null ? abstractC0172q6.hashCode() : 0);
        }

        public final String toString() {
            return "HandledData(contentResponse=" + this.f552a + ", outcome=" + this.f553b + ')';
        }
    }

    /* JADX INFO: renamed from: a.j0$b */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.utils.ExceptionHandler", m151441f = "ExceptionHandler.kt", m151442l = {30}, m151443m = "tryCall")
    public static final class b<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public Function1 f554l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f555m;

        /* JADX INFO: renamed from: o */
        public int f557o;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f555m = obj;
            this.f557o |= Integer.MIN_VALUE;
            return C0096j0.this.m105a(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Object m105a(Function1 function1, Function1 function2, Continuation continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f557o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f557o = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objInvoke = bVar.f555m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f557o;
        ContentResponse contentResponse = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        int i5 = 1;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objInvoke);
                bVar.f554l = function2;
                bVar.f557o = 1;
                objInvoke = function1.invoke(bVar);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Function1 function3 = bVar.f554l;
                ResultKt.m150695b(objInvoke);
            }
            ContentResponse contentResponse2 = (ContentResponse) objInvoke;
            if (contentResponse2.getCode() != 404) {
                return new a(contentResponse2, objArr4 == true ? 1 : 0, 2);
            }
            SPayApiError errorResponse = contentResponse2.getErrorResponse();
            Intrinsics.m151741g(errorResponse);
            return new a(contentResponse, new AbstractC0172q6.l(errorResponse), i5);
        } catch (SocketTimeoutException unused) {
            return new a(objArr3 == true ? 1 : 0, new AbstractC0172q6.o(), i5);
        } catch (UnknownHostException unused2) {
            return new a(objArr2 == true ? 1 : 0, new AbstractC0172q6.h(function2), i5);
        } catch (Exception unused3) {
            return new a(objArr == true ? 1 : 0, C0020b7.m16a(), i5);
        }
    }
}

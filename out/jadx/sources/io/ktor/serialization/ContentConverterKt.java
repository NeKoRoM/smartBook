package io.ktor.serialization;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import io.ktor.http.content.NullBody;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p391io.ByteReadChannel;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.reflect.KType;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a9\u0010\n\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0087@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"", "Lio/ktor/serialization/ContentConverter;", "Lio/ktor/utils/io/ByteReadChannel;", "body", "Lio/ktor/util/reflect/TypeInfo;", "typeInfo", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", C13832nb.f102271M, "", "a", "(Ljava/util/List;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/util/reflect/TypeInfo;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-serialization"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ContentConverterKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m148036a(List list, final ByteReadChannel byteReadChannel, final TypeInfo typeInfo, final Charset charset, Continuation continuation) throws ContentConvertException {
        ContentConverterKt$deserialize$1 contentConverterKt$deserialize$1;
        if (continuation instanceof ContentConverterKt$deserialize$1) {
            contentConverterKt$deserialize$1 = (ContentConverterKt$deserialize$1) continuation;
            int i3 = contentConverterKt$deserialize$1.f169088o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                contentConverterKt$deserialize$1.f169088o = i3 - Integer.MIN_VALUE;
            } else {
                contentConverterKt$deserialize$1 = new ContentConverterKt$deserialize$1(continuation);
            }
        } else {
            contentConverterKt$deserialize$1 = new ContentConverterKt$deserialize$1(continuation);
        }
        Object objM159072D = contentConverterKt$deserialize$1.f169087n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = contentConverterKt$deserialize$1.f169088o;
        if (i4 == 0) {
            ResultKt.m150695b(objM159072D);
            final Flow flowM159095a = FlowKt.m159095a(list);
            Flow<Object> flow = new Flow<Object>() { // from class: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2 */
                /* JADX INFO: loaded from: classes4.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
                public static final class C247482<T> implements FlowCollector {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ FlowCollector f169077b;

                    /* JADX INFO: renamed from: c */
                    final /* synthetic */ Charset f169078c;

                    /* JADX INFO: renamed from: d */
                    final /* synthetic */ TypeInfo f169079d;

                    /* JADX INFO: renamed from: f */
                    final /* synthetic */ ByteReadChannel f169080f;

                    /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1, reason: invalid class name */
                    /* JADX INFO: loaded from: classes3.dex */
                    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
                    @DebugMetadata(m151440c = "io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2", m151441f = "ContentConverter.kt", m151442l = {224, 223}, m151443m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {

                        /* JADX INFO: renamed from: l */
                        /* synthetic */ Object f169081l;

                        /* JADX INFO: renamed from: m */
                        int f169082m;

                        /* JADX INFO: renamed from: n */
                        Object f169083n;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f169081l = obj;
                            this.f169082m |= Integer.MIN_VALUE;
                            return C247482.this.emit(null, this);
                        }
                    }

                    public C247482(FlowCollector flowCollector, Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel) {
                        this.f169077b = flowCollector;
                        this.f169078c = charset;
                        this.f169079d = typeInfo;
                        this.f169080f = byteReadChannel;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        FlowCollector flowCollector;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i3 = anonymousClass1.f169082m;
                            if ((i3 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f169082m = i3 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f169081l;
                        Object objF = IntrinsicsKt.m151432f();
                        int i4 = anonymousClass1.f169082m;
                        if (i4 != 0) {
                            if (i4 == 1) {
                                flowCollector = (FlowCollector) anonymousClass1.f169083n;
                                ResultKt.m150695b(obj2);
                            } else {
                                if (i4 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m150695b(obj2);
                            }
                            return Unit.f175455a;
                        }
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector2 = this.f169077b;
                        Charset charset = this.f169078c;
                        TypeInfo typeInfo = this.f169079d;
                        ByteReadChannel byteReadChannel = this.f169080f;
                        anonymousClass1.f169083n = flowCollector2;
                        anonymousClass1.f169082m = 1;
                        Object objM148035a = ((ContentConverter) obj).m148035a(charset, typeInfo, byteReadChannel, anonymousClass1);
                        if (objM148035a == objF) {
                            return objF;
                        }
                        obj2 = objM148035a;
                        flowCollector = flowCollector2;
                        anonymousClass1.f169083n = null;
                        anonymousClass1.f169082m = 2;
                        if (flowCollector.emit(obj2, anonymousClass1) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector flowCollector, Continuation continuation2) {
                    Object objCollect = flowM159095a.collect(new C247482(flowCollector, charset, typeInfo, byteReadChannel), continuation2);
                    return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
                }
            };
            ContentConverterKt$deserialize$result$2 contentConverterKt$deserialize$result$2 = new ContentConverterKt$deserialize$result$2(byteReadChannel, null);
            contentConverterKt$deserialize$1.f169085l = byteReadChannel;
            contentConverterKt$deserialize$1.f169086m = typeInfo;
            contentConverterKt$deserialize$1.f169088o = 1;
            objM159072D = FlowKt.m159072D(flow, contentConverterKt$deserialize$result$2, contentConverterKt$deserialize$1);
            if (objM159072D == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            typeInfo = (TypeInfo) contentConverterKt$deserialize$1.f169086m;
            byteReadChannel = (ByteReadChannel) contentConverterKt$deserialize$1.f169085l;
            ResultKt.m150695b(objM159072D);
        }
        if (objM159072D != null) {
            return objM159072D;
        }
        if (!byteReadChannel.mo148439U()) {
            return byteReadChannel;
        }
        KType kotlinType = typeInfo.getKotlinType();
        if (kotlinType != null && kotlinType.mo151826p()) {
            return NullBody.f168315a;
        }
        throw new ContentConvertException("No suitable converter found for " + typeInfo, null, 2, null);
    }
}

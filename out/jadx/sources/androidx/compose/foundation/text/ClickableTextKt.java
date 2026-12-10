package androidx.compose.foundation.text;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.MultiParagraph;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001av\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u008c\u0001\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001e\u0010\u0019\u001a\u00020\u0006*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "text", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "", "softWrap", "Landroidx/compose/ui/text/style/TextOverflow;", "overflow", "", "maxLines", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "onTextLayout", "onClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "onHover", "a", "(Landroidx/compose/ui/text/AnnotatedString;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/text/MultiParagraph;", "Landroidx/compose/ui/geometry/Offset;", "positionOffset", "e", "(Landroidx/compose/ui/text/MultiParagraph;J)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ClickableTextKt {
    /* JADX WARN: Code duplicated, block: B:102:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x012a  */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0136  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:111:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0146  */
    /* JADX WARN: Code duplicated, block: B:114:0x014d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0151  */
    /* JADX WARN: Code duplicated, block: B:117:0x0154  */
    /* JADX WARN: Code duplicated, block: B:120:0x015c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0171  */
    /* JADX WARN: Code duplicated, block: B:126:0x0186  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:151:0x023b  */
    /* JADX WARN: Code duplicated, block: B:155:0x024b  */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    /* JADX INFO: renamed from: a */
    public static final void m6991a(final AnnotatedString annotatedString, final Function1 function1, Modifier modifier, TextStyle textStyle, boolean z2, int i3, int i4, Function1 function2, final Function1 function3, Composer composer, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        TextStyle textStyle2;
        int i9;
        int i10;
        boolean z3;
        int i11;
        int i12;
        int iM23501a;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        TextStyle textStyleM22446a;
        boolean z4;
        int i19;
        final Function1 function4;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        Object objMo14909L2;
        CoroutineScope coroutineScope;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objMo14909L3;
        boolean z8;
        Object objMo14909L4;
        final TextStyle textStyle3;
        final boolean z9;
        final int i20;
        final Modifier modifier3;
        final int i21;
        final Function1 function5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1020774372);
        if ((i6 & 1) != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (composerMo14944y.mo14935p(annotatedString) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i6 & 2) != 0) {
            i7 |= 48;
        } else if ((i5 & 48) == 0) {
            i7 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        int i22 = i6 & 4;
        if (i22 == 0) {
            if ((i5 & 384) == 0) {
                modifier2 = modifier;
                i7 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i8 = i6 & 8;
            if (i8 != 0) {
                if ((i5 & 3072) == 0) {
                    textStyle2 = textStyle;
                    if (composerMo14944y.mo14935p(textStyle2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i7 |= i9;
                }
                i10 = i6 & 16;
                if (i10 != 0) {
                    if ((i5 & 24576) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i7 |= i11;
                    }
                    i12 = i6 & 32;
                    if (i12 != 0) {
                        i7 |= 196608;
                        iM23501a = i3;
                    } else {
                        iM23501a = i3;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(iM23501a)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i7 |= i13;
                        }
                    }
                    i14 = i6 & 64;
                    if (i14 != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14940u(i4)) {
                            i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i15 = 524288;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 128;
                    if (i16 != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 256) != 0) {
                        i7 |= 100663296;
                    } else if ((i5 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i7 |= i18;
                    }
                    if ((38347923 & i7) == 38347922 || !composerMo14944y.mo14921b()) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        }
                        if (i14 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i4;
                        }
                        if (i16 != 0) {
                            function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                /* JADX INFO: renamed from: b */
                                public final void m6999b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6999b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function4 = function2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                            objMo14909L2 = compositionScopedCoroutineScopeCanceller;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        boolean zMo14911N = composerMo14944y.mo14911N(coroutineScope);
                        if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z10 = zMo14911N | z5;
                        if ((234881024 & i7) == 67108864) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z10 | z6;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z7 || objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Modifier modifierMo2732j0 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion2, function3, function1, (Function2) objMo14909L3));
                        if ((29360128 & i7) == 8388608) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z8 || objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m7000b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function4.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m7000b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        int i23 = i7 >> 3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j0, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i23 & 896) | (i23 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textStyle3 = textStyleM22446a;
                        z9 = z4;
                        i20 = iM23501a;
                        modifier3 = modifier2;
                        i21 = i19;
                        function5 = function4;
                    } else {
                        composerMo14944y.mo14930k();
                        i20 = iM23501a;
                        modifier3 = modifier2;
                        textStyle3 = textStyle2;
                        z9 = z3;
                        i21 = i4;
                        function5 = function2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7001b(Composer composer2, int i24) {
                                ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m7001b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                z3 = z2;
                i12 = i6 & 32;
                if (i12 != 0) {
                    i7 |= 196608;
                    iM23501a = i3;
                } else {
                    iM23501a = i3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(iM23501a)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i7 |= i13;
                    }
                }
                i14 = i6 & 64;
                if (i14 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(i4)) {
                        i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i15 = 524288;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 128;
                if (i16 != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                if ((i6 & 256) != 0) {
                    i7 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i7 |= i18;
                }
                if ((38347923 & i7) == 38347922) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    }
                    if (i14 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i4;
                    }
                    if (i16 != 0) {
                        function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            /* JADX INFO: renamed from: b */
                            public final void m6999b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6999b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                        objMo14909L2 = compositionScopedCoroutineScopeCanceller2;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    boolean zMo14911N2 = composerMo14944y.mo14911N(coroutineScope);
                    if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z11 = zMo14911N2 | z5;
                    if ((234881024 & i7) == 67108864) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z11 | z6;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierMo2732j1 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion3, function3, function1, (Function2) objMo14909L3));
                    if ((29360128 & i7) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    int i24 = i7 >> 3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j1, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i24 & 896) | (i24 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textStyle3 = textStyleM22446a;
                    z9 = z4;
                    i20 = iM23501a;
                    modifier3 = modifier2;
                    i21 = i19;
                    function5 = function4;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    }
                    if (i14 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i4;
                    }
                    if (i16 != 0) {
                        function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            /* JADX INFO: renamed from: b */
                            public final void m6999b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6999b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                        objMo14909L2 = compositionScopedCoroutineScopeCanceller3;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    boolean zMo14911N3 = composerMo14944y.mo14911N(coroutineScope);
                    if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z12 = zMo14911N3 | z5;
                    if ((234881024 & i7) == 67108864) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z12 | z6;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierMo2732j2 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion4, function3, function1, (Function2) objMo14909L3));
                    if ((29360128 & i7) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    int i25 = i7 >> 3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j2, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i25 & 896) | (i25 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textStyle3 = textStyleM22446a;
                    z9 = z4;
                    i20 = iM23501a;
                    modifier3 = modifier2;
                    i21 = i19;
                    function5 = function4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7001b(Composer composer2, int i26) {
                            ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m7001b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            textStyle2 = textStyle;
            i10 = i6 & 16;
            if (i10 != 0) {
                if ((i5 & 24576) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 32;
                if (i12 != 0) {
                    i7 |= 196608;
                    iM23501a = i3;
                } else {
                    iM23501a = i3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(iM23501a)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i7 |= i13;
                    }
                }
                i14 = i6 & 64;
                if (i14 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(i4)) {
                        i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i15 = 524288;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 128;
                if (i16 != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                if ((i6 & 256) != 0) {
                    i7 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i7 |= i18;
                }
                if ((38347923 & i7) == 38347922) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    }
                    if (i14 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i4;
                    }
                    if (i16 != 0) {
                        function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            /* JADX INFO: renamed from: b */
                            public final void m6999b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6999b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                        objMo14909L2 = compositionScopedCoroutineScopeCanceller4;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    boolean zMo14911N4 = composerMo14944y.mo14911N(coroutineScope);
                    if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z13 = zMo14911N4 | z5;
                    if ((234881024 & i7) == 67108864) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z13 | z6;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierMo2732j3 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion5, function3, function1, (Function2) objMo14909L3));
                    if ((29360128 & i7) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    int i26 = i7 >> 3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j3, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i26 & 896) | (i26 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textStyle3 = textStyleM22446a;
                    z9 = z4;
                    i20 = iM23501a;
                    modifier3 = modifier2;
                    i21 = i19;
                    function5 = function4;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    }
                    if (i14 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i4;
                    }
                    if (i16 != 0) {
                        function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            /* JADX INFO: renamed from: b */
                            public final void m6999b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6999b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                        objMo14909L2 = compositionScopedCoroutineScopeCanceller5;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    boolean zMo14911N5 = composerMo14944y.mo14911N(coroutineScope);
                    if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z14 = zMo14911N5 | z5;
                    if ((234881024 & i7) == 67108864) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z14 | z6;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierMo2732j4 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion6, function3, function1, (Function2) objMo14909L3));
                    if ((29360128 & i7) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    int i27 = i7 >> 3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j4, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i27 & 896) | (i27 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textStyle3 = textStyleM22446a;
                    z9 = z4;
                    i20 = iM23501a;
                    modifier3 = modifier2;
                    i21 = i19;
                    function5 = function4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7001b(Composer composer2, int i28) {
                            ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m7001b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            z3 = z2;
            i12 = i6 & 32;
            if (i12 != 0) {
                i7 |= 196608;
                iM23501a = i3;
            } else {
                iM23501a = i3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(iM23501a)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 64;
            if (i14 != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14940u(i4)) {
                    i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i15 = 524288;
                }
                i7 |= i15;
            }
            i16 = i6 & 128;
            if (i16 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
            if ((i6 & 256) != 0) {
                i7 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i7 |= i18;
            }
            if ((38347923 & i7) == 38347922) {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                }
                if (i14 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i4;
                }
                if (i16 != 0) {
                    function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        /* JADX INFO: renamed from: b */
                        public final void m6999b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6999b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function4 = function2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                    objMo14909L2 = compositionScopedCoroutineScopeCanceller6;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                Modifier.Companion companion7 = Modifier.INSTANCE;
                boolean zMo14911N6 = composerMo14944y.mo14911N(coroutineScope);
                if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z15 = zMo14911N6 | z5;
                if ((234881024 & i7) == 67108864) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z15 | z6;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierMo2732j5 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion7, function3, function1, (Function2) objMo14909L3));
                if ((29360128 & i7) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                int i28 = i7 >> 3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j5, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i28 & 896) | (i28 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textStyle3 = textStyleM22446a;
                z9 = z4;
                i20 = iM23501a;
                modifier3 = modifier2;
                i21 = i19;
                function5 = function4;
            } else {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                }
                if (i14 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i4;
                }
                if (i16 != 0) {
                    function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        /* JADX INFO: renamed from: b */
                        public final void m6999b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6999b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function4 = function2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                    objMo14909L2 = compositionScopedCoroutineScopeCanceller7;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                Modifier.Companion companion8 = Modifier.INSTANCE;
                boolean zMo14911N7 = composerMo14944y.mo14911N(coroutineScope);
                if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z16 = zMo14911N7 | z5;
                if ((234881024 & i7) == 67108864) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z16 | z6;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierMo2732j6 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion8, function3, function1, (Function2) objMo14909L3));
                if ((29360128 & i7) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                int i29 = i7 >> 3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j6, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i29 & 896) | (i29 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textStyle3 = textStyleM22446a;
                z9 = z4;
                i20 = iM23501a;
                modifier3 = modifier2;
                i21 = i19;
                function5 = function4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7001b(Composer composer2, int i210) {
                        ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m7001b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        modifier2 = modifier;
        i8 = i6 & 8;
        if (i8 != 0) {
            if ((i5 & 3072) == 0) {
                textStyle2 = textStyle;
                if (composerMo14944y.mo14935p(textStyle2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i7 |= i9;
            }
            i10 = i6 & 16;
            if (i10 != 0) {
                if ((i5 & 24576) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 32;
                if (i12 != 0) {
                    i7 |= 196608;
                    iM23501a = i3;
                } else {
                    iM23501a = i3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(iM23501a)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i7 |= i13;
                    }
                }
                i14 = i6 & 64;
                if (i14 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(i4)) {
                        i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i15 = 524288;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 128;
                if (i16 != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                if ((i6 & 256) != 0) {
                    i7 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i7 |= i18;
                }
                if ((38347923 & i7) == 38347922) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    }
                    if (i14 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i4;
                    }
                    if (i16 != 0) {
                        function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            /* JADX INFO: renamed from: b */
                            public final void m6999b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6999b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller8);
                        objMo14909L2 = compositionScopedCoroutineScopeCanceller8;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    boolean zMo14911N8 = composerMo14944y.mo14911N(coroutineScope);
                    if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z17 = zMo14911N8 | z5;
                    if ((234881024 & i7) == 67108864) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z17 | z6;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierMo2732j7 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion9, function3, function1, (Function2) objMo14909L3));
                    if ((29360128 & i7) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    int i210 = i7 >> 3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j7, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i210 & 896) | (i210 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textStyle3 = textStyleM22446a;
                    z9 = z4;
                    i20 = iM23501a;
                    modifier3 = modifier2;
                    i21 = i19;
                    function5 = function4;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    }
                    if (i14 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i4;
                    }
                    if (i16 != 0) {
                        function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            /* JADX INFO: renamed from: b */
                            public final void m6999b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6999b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller9);
                        objMo14909L2 = compositionScopedCoroutineScopeCanceller9;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    boolean zMo14911N9 = composerMo14944y.mo14911N(coroutineScope);
                    if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z18 = zMo14911N9 | z5;
                    if ((234881024 & i7) == 67108864) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z18 | z6;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierMo2732j8 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion10, function3, function1, (Function2) objMo14909L3));
                    if ((29360128 & i7) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m7000b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function4.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7000b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    int i211 = i7 >> 3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j8, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i211 & 896) | (i211 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textStyle3 = textStyleM22446a;
                    z9 = z4;
                    i20 = iM23501a;
                    modifier3 = modifier2;
                    i21 = i19;
                    function5 = function4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7001b(Composer composer2, int i212) {
                            ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m7001b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            z3 = z2;
            i12 = i6 & 32;
            if (i12 != 0) {
                i7 |= 196608;
                iM23501a = i3;
            } else {
                iM23501a = i3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(iM23501a)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 64;
            if (i14 != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14940u(i4)) {
                    i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i15 = 524288;
                }
                i7 |= i15;
            }
            i16 = i6 & 128;
            if (i16 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
            if ((i6 & 256) != 0) {
                i7 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i7 |= i18;
            }
            if ((38347923 & i7) == 38347922) {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                }
                if (i14 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i4;
                }
                if (i16 != 0) {
                    function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        /* JADX INFO: renamed from: b */
                        public final void m6999b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6999b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function4 = function2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller10);
                    objMo14909L2 = compositionScopedCoroutineScopeCanceller10;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                Modifier.Companion companion11 = Modifier.INSTANCE;
                boolean zMo14911N10 = composerMo14944y.mo14911N(coroutineScope);
                if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z19 = zMo14911N10 | z5;
                if ((234881024 & i7) == 67108864) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z19 | z6;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierMo2732j9 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion11, function3, function1, (Function2) objMo14909L3));
                if ((29360128 & i7) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                int i212 = i7 >> 3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j9, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i212 & 896) | (i212 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textStyle3 = textStyleM22446a;
                z9 = z4;
                i20 = iM23501a;
                modifier3 = modifier2;
                i21 = i19;
                function5 = function4;
            } else {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                }
                if (i14 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i4;
                }
                if (i16 != 0) {
                    function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        /* JADX INFO: renamed from: b */
                        public final void m6999b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6999b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function4 = function2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11);
                    objMo14909L2 = compositionScopedCoroutineScopeCanceller11;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                Modifier.Companion companion12 = Modifier.INSTANCE;
                boolean zMo14911N11 = composerMo14944y.mo14911N(coroutineScope);
                if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z110 = zMo14911N11 | z5;
                if ((234881024 & i7) == 67108864) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z110 | z6;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierMo2732j10 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion12, function3, function1, (Function2) objMo14909L3));
                if ((29360128 & i7) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                int i213 = i7 >> 3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j10, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i213 & 896) | (i213 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textStyle3 = textStyleM22446a;
                z9 = z4;
                i20 = iM23501a;
                modifier3 = modifier2;
                i21 = i19;
                function5 = function4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7001b(Composer composer2, int i214) {
                        ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m7001b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        textStyle2 = textStyle;
        i10 = i6 & 16;
        if (i10 != 0) {
            if ((i5 & 24576) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i7 |= i11;
            }
            i12 = i6 & 32;
            if (i12 != 0) {
                i7 |= 196608;
                iM23501a = i3;
            } else {
                iM23501a = i3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(iM23501a)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 64;
            if (i14 != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14940u(i4)) {
                    i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i15 = 524288;
                }
                i7 |= i15;
            }
            i16 = i6 & 128;
            if (i16 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
            if ((i6 & 256) != 0) {
                i7 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i7 |= i18;
            }
            if ((38347923 & i7) == 38347922) {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                }
                if (i14 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i4;
                }
                if (i16 != 0) {
                    function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        /* JADX INFO: renamed from: b */
                        public final void m6999b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6999b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function4 = function2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller12);
                    objMo14909L2 = compositionScopedCoroutineScopeCanceller12;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                Modifier.Companion companion13 = Modifier.INSTANCE;
                boolean zMo14911N12 = composerMo14944y.mo14911N(coroutineScope);
                if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z111 = zMo14911N12 | z5;
                if ((234881024 & i7) == 67108864) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z111 | z6;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierMo2732j11 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion13, function3, function1, (Function2) objMo14909L3));
                if ((29360128 & i7) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                int i214 = i7 >> 3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j11, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i214 & 896) | (i214 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textStyle3 = textStyleM22446a;
                z9 = z4;
                i20 = iM23501a;
                modifier3 = modifier2;
                i21 = i19;
                function5 = function4;
            } else {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                }
                if (i14 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i4;
                }
                if (i16 != 0) {
                    function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        /* JADX INFO: renamed from: b */
                        public final void m6999b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6999b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function4 = function2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller13);
                    objMo14909L2 = compositionScopedCoroutineScopeCanceller13;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                Modifier.Companion companion14 = Modifier.INSTANCE;
                boolean zMo14911N13 = composerMo14944y.mo14911N(coroutineScope);
                if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z112 = zMo14911N13 | z5;
                if ((234881024 & i7) == 67108864) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z112 | z6;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierMo2732j12 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion14, function3, function1, (Function2) objMo14909L3));
                if ((29360128 & i7) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7000b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function4.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7000b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                int i215 = i7 >> 3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j12, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i215 & 896) | (i215 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textStyle3 = textStyleM22446a;
                z9 = z4;
                i20 = iM23501a;
                modifier3 = modifier2;
                i21 = i19;
                function5 = function4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7001b(Composer composer2, int i216) {
                        ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m7001b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 24576;
        z3 = z2;
        i12 = i6 & 32;
        if (i12 != 0) {
            i7 |= 196608;
            iM23501a = i3;
        } else {
            iM23501a = i3;
            if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14940u(iM23501a)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i7 |= i13;
            }
        }
        i14 = i6 & 64;
        if (i14 != 0) {
            i7 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            if (composerMo14944y.mo14940u(i4)) {
                i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i15 = 524288;
            }
            i7 |= i15;
        }
        i16 = i6 & 128;
        if (i16 != 0) {
            i7 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i7 |= i17;
        }
        if ((i6 & 256) != 0) {
            i7 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i7 |= i18;
        }
        if ((38347923 & i7) == 38347922) {
            if (i22 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i8 != 0) {
                textStyleM22446a = TextStyle.INSTANCE.m22446a();
            } else {
                textStyleM22446a = textStyle2;
            }
            if (i10 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i12 != 0) {
                iM23501a = TextOverflow.INSTANCE.m23501a();
            }
            if (i14 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i4;
            }
            if (i16 != 0) {
                function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                    /* JADX INFO: renamed from: b */
                    public final void m6999b(TextLayoutResult textLayoutResult) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6999b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
            } else {
                function4 = function2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller14);
                objMo14909L2 = compositionScopedCoroutineScopeCanceller14;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
            Modifier.Companion companion15 = Modifier.INSTANCE;
            boolean zMo14911N14 = composerMo14944y.mo14911N(coroutineScope);
            if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z113 = zMo14911N14 | z5;
            if ((234881024 & i7) == 67108864) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z113 | z6;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierMo2732j13 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion15, function3, function1, (Function2) objMo14909L3));
            if ((29360128 & i7) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z8) {
                objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7000b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function4.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m7000b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7000b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function4.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m7000b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            int i216 = i7 >> 3;
            BasicTextKt.m6963d(annotatedString, modifierMo2732j13, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i216 & 896) | (i216 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textStyle3 = textStyleM22446a;
            z9 = z4;
            i20 = iM23501a;
            modifier3 = modifier2;
            i21 = i19;
            function5 = function4;
        } else {
            if (i22 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i8 != 0) {
                textStyleM22446a = TextStyle.INSTANCE.m22446a();
            } else {
                textStyleM22446a = textStyle2;
            }
            if (i10 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i12 != 0) {
                iM23501a = TextOverflow.INSTANCE.m23501a();
            }
            if (i14 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i4;
            }
            if (i16 != 0) {
                function4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                    /* JADX INFO: renamed from: b */
                    public final void m6999b(TextLayoutResult textLayoutResult) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6999b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
            } else {
                function4 = function2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1020774372, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller15);
                objMo14909L2 = compositionScopedCoroutineScopeCanceller15;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
            Modifier.Companion companion16 = Modifier.INSTANCE;
            boolean zMo14911N15 = composerMo14944y.mo14911N(coroutineScope);
            if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z114 = zMo14911N15 | z5;
            if ((234881024 & i7) == 67108864) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z114 | z6;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, mutableState, function3, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierMo2732j14 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19500c(companion16, function3, function1, (Function2) objMo14909L3));
            if ((29360128 & i7) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z8) {
                objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7000b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function4.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m7000b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7000b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function4.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m7000b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            int i217 = i7 >> 3;
            BasicTextKt.m6963d(annotatedString, modifierMo2732j14, textStyleM22446a, (Function1) objMo14909L4, iM23501a, z4, i19, 0, null, null, composerMo14944y, (i7 & 14) | (i217 & 896) | (i217 & 57344) | (458752 & (i7 << 3)) | (i7 & 3670016), 896);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textStyle3 = textStyleM22446a;
            z9 = z4;
            i20 = iM23501a;
            modifier3 = modifier2;
            i21 = i19;
            function5 = function4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m7001b(Composer composer2, int i218) {
                    ClickableTextKt.m6991a(annotatedString, function1, modifier3, textStyle3, z9, i20, i21, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m7001b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x012b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:111:0x013c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0152  */
    /* JADX WARN: Code duplicated, block: B:117:0x0168  */
    /* JADX WARN: Code duplicated, block: B:118:0x016a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0171  */
    /* JADX WARN: Code duplicated, block: B:123:0x0177  */
    /* JADX WARN: Code duplicated, block: B:126:0x0192  */
    /* JADX WARN: Code duplicated, block: B:129:0x019a  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    /* JADX WARN: Code duplicated, block: B:99:0x011c  */
    /* JADX INFO: renamed from: b */
    public static final void m6992b(final AnnotatedString annotatedString, Modifier modifier, TextStyle textStyle, boolean z2, int i3, int i4, Function1 function1, final Function1 function2, Composer composer, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        TextStyle textStyle2;
        int i9;
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        TextStyle textStyleM22446a;
        boolean z4;
        int iM23501a;
        final Function1 function3;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        boolean z5;
        Object objMo14909L2;
        boolean z6;
        Object objMo14909L3;
        final boolean z7;
        final int i21;
        final Function1 function4;
        final Modifier modifier3;
        final int i22;
        final TextStyle textStyle3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-246609449);
        if ((i6 & 1) != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (composerMo14944y.mo14935p(annotatedString) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i23 = i6 & 2;
        if (i23 == 0) {
            if ((i5 & 48) == 0) {
                modifier2 = modifier;
                i7 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                if ((i5 & 384) == 0) {
                    textStyle2 = textStyle;
                    if (composerMo14944y.mo14935p(textStyle2)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i7 |= i9;
                }
                i10 = i6 & 8;
                if (i10 != 0) {
                    if ((i5 & 3072) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i11 = C13781a.f101803n;
                        } else {
                            i11 = 1024;
                        }
                        i7 |= i11;
                    }
                    i12 = i6 & 16;
                    if (i12 != 0) {
                        if ((i5 & 24576) == 0) {
                            i13 = i3;
                            if (composerMo14944y.mo14940u(i13)) {
                                i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i14 = Segment.SIZE;
                            }
                            i7 |= i14;
                        }
                        i15 = i6 & 32;
                        if (i15 != 0) {
                            i7 |= 196608;
                            i16 = i4;
                        } else {
                            i16 = i4;
                            if ((i5 & 196608) == 0) {
                                if (composerMo14944y.mo14940u(i16)) {
                                    i17 = 131072;
                                } else {
                                    i17 = 65536;
                                }
                                i7 |= i17;
                            }
                        }
                        i18 = i6 & 64;
                        if (i18 != 0) {
                            i7 |= 1572864;
                        } else if ((i5 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i19 = 524288;
                            }
                            i7 |= i19;
                        }
                        if ((i6 & 128) != 0) {
                            i7 |= 12582912;
                        } else if ((i5 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function2)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i7 |= i20;
                        }
                        if ((4793491 & i7) == 4793490 || !composerMo14944y.mo14921b()) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle2;
                            }
                            if (i10 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if (i12 != 0) {
                                iM23501a = TextOverflow.INSTANCE.m23501a();
                            } else {
                                iM23501a = i13;
                            }
                            if (i15 != 0) {
                                i16 = Integer.MAX_VALUE;
                            }
                            if (i18 != 0) {
                                function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                    /* JADX INFO: renamed from: b */
                                    public final void m6996b(TextLayoutResult textLayoutResult) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m6996b((TextLayoutResult) obj);
                                        return Unit.f175455a;
                                    }
                                };
                            } else {
                                function3 = function1;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableState = (MutableState) objMo14909L;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            if ((i7 & 29360128) == 8388608) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z5 || objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            Modifier modifierMo2732j0 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion2, function2, (Function2) objMo14909L2));
                            z6 = (i7 & 3670016) == 1048576;
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z6 || objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m6997b(TextLayoutResult textLayoutResult) {
                                        mutableState.setValue(textLayoutResult);
                                        function3.invoke(textLayoutResult);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m6997b((TextLayoutResult) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            Function1 function5 = function3;
                            BasicTextKt.m6963d(annotatedString, modifierMo2732j0, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z7 = z4;
                            i21 = iM23501a;
                            function4 = function5;
                            modifier3 = modifier2;
                            i22 = i16;
                            textStyle3 = textStyleM22446a;
                        } else {
                            composerMo14944y.mo14930k();
                            function4 = function1;
                            modifier3 = modifier2;
                            z7 = z3;
                            i21 = i13;
                            i22 = i16;
                            textStyle3 = textStyle2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6998b(Composer composer2, int i24) {
                                    ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6998b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i7 |= 24576;
                    i13 = i3;
                    i15 = i6 & 32;
                    if (i15 != 0) {
                        i7 |= 196608;
                        i16 = i4;
                    } else {
                        i16 = i4;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(i16)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i7 |= i17;
                        }
                    }
                    i18 = i6 & 64;
                    if (i18 != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i7 |= i19;
                    }
                    if ((i6 & 128) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i7 |= i20;
                    }
                    if ((4793491 & i7) == 4793490) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j1 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion3, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function6 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j1, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function6;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j2 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion4, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function7 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j2, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function7;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6998b(Composer composer2, int i24) {
                                ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6998b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 3072;
                z3 = z2;
                i12 = i6 & 16;
                if (i12 != 0) {
                    if ((i5 & 24576) == 0) {
                        i13 = i3;
                        if (composerMo14944y.mo14940u(i13)) {
                            i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i14 = Segment.SIZE;
                        }
                        i7 |= i14;
                    }
                    i15 = i6 & 32;
                    if (i15 != 0) {
                        i7 |= 196608;
                        i16 = i4;
                    } else {
                        i16 = i4;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(i16)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i7 |= i17;
                        }
                    }
                    i18 = i6 & 64;
                    if (i18 != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i7 |= i19;
                    }
                    if ((i6 & 128) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i7 |= i20;
                    }
                    if ((4793491 & i7) == 4793490) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j3 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion5, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function8 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j3, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function8;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j4 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion6, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function9 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j4, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function9;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6998b(Composer composer2, int i24) {
                                ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6998b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i13 = i3;
                i15 = i6 & 32;
                if (i15 != 0) {
                    i7 |= 196608;
                    i16 = i4;
                } else {
                    i16 = i4;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 64;
                if (i18 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i7 |= i19;
                }
                if ((i6 & 128) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i7 |= i20;
                }
                if ((4793491 & i7) == 4793490) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j5 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion7, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function10 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j5, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function10;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j6 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion8, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function11 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j6, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function11;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6998b(Composer composer2, int i24) {
                            ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6998b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 384;
            textStyle2 = textStyle;
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i5 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = C13781a.f101803n;
                    } else {
                        i11 = 1024;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 16;
                if (i12 != 0) {
                    if ((i5 & 24576) == 0) {
                        i13 = i3;
                        if (composerMo14944y.mo14940u(i13)) {
                            i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i14 = Segment.SIZE;
                        }
                        i7 |= i14;
                    }
                    i15 = i6 & 32;
                    if (i15 != 0) {
                        i7 |= 196608;
                        i16 = i4;
                    } else {
                        i16 = i4;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(i16)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i7 |= i17;
                        }
                    }
                    i18 = i6 & 64;
                    if (i18 != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i7 |= i19;
                    }
                    if ((i6 & 128) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i7 |= i20;
                    }
                    if ((4793491 & i7) == 4793490) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j7 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion9, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function12 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j7, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function12;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion10 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j8 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion10, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function13 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j8, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function13;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6998b(Composer composer2, int i24) {
                                ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6998b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i13 = i3;
                i15 = i6 & 32;
                if (i15 != 0) {
                    i7 |= 196608;
                    i16 = i4;
                } else {
                    i16 = i4;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 64;
                if (i18 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i7 |= i19;
                }
                if ((i6 & 128) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i7 |= i20;
                }
                if ((4793491 & i7) == 4793490) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j9 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion11, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function14 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j9, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function14;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j10 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion12, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function15 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j10, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function15;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6998b(Composer composer2, int i24) {
                            ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6998b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            z3 = z2;
            i12 = i6 & 16;
            if (i12 != 0) {
                if ((i5 & 24576) == 0) {
                    i13 = i3;
                    if (composerMo14944y.mo14940u(i13)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i14 = Segment.SIZE;
                    }
                    i7 |= i14;
                }
                i15 = i6 & 32;
                if (i15 != 0) {
                    i7 |= 196608;
                    i16 = i4;
                } else {
                    i16 = i4;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 64;
                if (i18 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i7 |= i19;
                }
                if ((i6 & 128) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i7 |= i20;
                }
                if ((4793491 & i7) == 4793490) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j11 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion13, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function16 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j11, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function16;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion14 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j12 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion14, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function17 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j12, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function17;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6998b(Composer composer2, int i24) {
                            ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6998b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i13 = i3;
            i15 = i6 & 32;
            if (i15 != 0) {
                i7 |= 196608;
                i16 = i4;
            } else {
                i16 = i4;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 64;
            if (i18 != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i7 |= i19;
            }
            if ((i6 & 128) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i7 |= i20;
            }
            if ((4793491 & i7) == 4793490) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion15 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j13 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion15, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function18 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j13, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function18;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion16 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j14 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion16, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function19 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j14, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function19;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6998b(Composer composer2, int i24) {
                        ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6998b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 48;
        modifier2 = modifier;
        i8 = i6 & 4;
        if (i8 != 0) {
            if ((i5 & 384) == 0) {
                textStyle2 = textStyle;
                if (composerMo14944y.mo14935p(textStyle2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i5 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = C13781a.f101803n;
                    } else {
                        i11 = 1024;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 16;
                if (i12 != 0) {
                    if ((i5 & 24576) == 0) {
                        i13 = i3;
                        if (composerMo14944y.mo14940u(i13)) {
                            i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i14 = Segment.SIZE;
                        }
                        i7 |= i14;
                    }
                    i15 = i6 & 32;
                    if (i15 != 0) {
                        i7 |= 196608;
                        i16 = i4;
                    } else {
                        i16 = i4;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(i16)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i7 |= i17;
                        }
                    }
                    i18 = i6 & 64;
                    if (i18 != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i7 |= i19;
                    }
                    if ((i6 & 128) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i7 |= i20;
                    }
                    if ((4793491 & i7) == 4793490) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion17 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j15 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion17, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function110 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j15, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function110;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle2;
                        }
                        if (i10 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i12 != 0) {
                            iM23501a = TextOverflow.INSTANCE.m23501a();
                        } else {
                            iM23501a = i13;
                        }
                        if (i15 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                /* JADX INFO: renamed from: b */
                                public final void m6996b(TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6996b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function3 = function1;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        Modifier.Companion companion18 = Modifier.INSTANCE;
                        if ((i7 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierMo2732j16 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion18, function2, (Function2) objMo14909L2));
                        if ((i7 & 3670016) == 1048576) {
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z6) {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6997b(TextLayoutResult textLayoutResult) {
                                    mutableState.setValue(textLayoutResult);
                                    function3.invoke(textLayoutResult);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6997b((TextLayoutResult) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function1 function111 = function3;
                        BasicTextKt.m6963d(annotatedString, modifierMo2732j16, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z4;
                        i21 = iM23501a;
                        function4 = function111;
                        modifier3 = modifier2;
                        i22 = i16;
                        textStyle3 = textStyleM22446a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6998b(Composer composer2, int i24) {
                                ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6998b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i13 = i3;
                i15 = i6 & 32;
                if (i15 != 0) {
                    i7 |= 196608;
                    i16 = i4;
                } else {
                    i16 = i4;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 64;
                if (i18 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i7 |= i19;
                }
                if ((i6 & 128) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i7 |= i20;
                }
                if ((4793491 & i7) == 4793490) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion19 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j17 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion19, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function112 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j17, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function112;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion110 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j18 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion110, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function113 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j18, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function113;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6998b(Composer composer2, int i24) {
                            ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6998b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            z3 = z2;
            i12 = i6 & 16;
            if (i12 != 0) {
                if ((i5 & 24576) == 0) {
                    i13 = i3;
                    if (composerMo14944y.mo14940u(i13)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i14 = Segment.SIZE;
                    }
                    i7 |= i14;
                }
                i15 = i6 & 32;
                if (i15 != 0) {
                    i7 |= 196608;
                    i16 = i4;
                } else {
                    i16 = i4;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 64;
                if (i18 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i7 |= i19;
                }
                if ((i6 & 128) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i7 |= i20;
                }
                if ((4793491 & i7) == 4793490) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion111 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j19 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion111, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function114 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j19, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function114;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion112 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j110 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion112, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function115 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j110, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function115;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6998b(Composer composer2, int i24) {
                            ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6998b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i13 = i3;
            i15 = i6 & 32;
            if (i15 != 0) {
                i7 |= 196608;
                i16 = i4;
            } else {
                i16 = i4;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 64;
            if (i18 != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i7 |= i19;
            }
            if ((i6 & 128) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i7 |= i20;
            }
            if ((4793491 & i7) == 4793490) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion113 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j111 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion113, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function116 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j111, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function116;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion114 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j112 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion114, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function117 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j112, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function117;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6998b(Composer composer2, int i24) {
                        ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6998b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        textStyle2 = textStyle;
        i10 = i6 & 8;
        if (i10 != 0) {
            if ((i5 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = C13781a.f101803n;
                } else {
                    i11 = 1024;
                }
                i7 |= i11;
            }
            i12 = i6 & 16;
            if (i12 != 0) {
                if ((i5 & 24576) == 0) {
                    i13 = i3;
                    if (composerMo14944y.mo14940u(i13)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i14 = Segment.SIZE;
                    }
                    i7 |= i14;
                }
                i15 = i6 & 32;
                if (i15 != 0) {
                    i7 |= 196608;
                    i16 = i4;
                } else {
                    i16 = i4;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 64;
                if (i18 != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i7 |= i19;
                }
                if ((i6 & 128) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i7 |= i20;
                }
                if ((4793491 & i7) == 4793490) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion115 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j113 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion115, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function118 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j113, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function118;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle2;
                    }
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i12 != 0) {
                        iM23501a = TextOverflow.INSTANCE.m23501a();
                    } else {
                        iM23501a = i13;
                    }
                    if (i15 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            /* JADX INFO: renamed from: b */
                            public final void m6996b(TextLayoutResult textLayoutResult) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6996b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    Modifier.Companion companion116 = Modifier.INSTANCE;
                    if ((i7 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierMo2732j114 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion116, function2, (Function2) objMo14909L2));
                    if ((i7 & 3670016) == 1048576) {
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z6) {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6997b(TextLayoutResult textLayoutResult) {
                                mutableState.setValue(textLayoutResult);
                                function3.invoke(textLayoutResult);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6997b((TextLayoutResult) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Function1 function119 = function3;
                    BasicTextKt.m6963d(annotatedString, modifierMo2732j114, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z4;
                    i21 = iM23501a;
                    function4 = function119;
                    modifier3 = modifier2;
                    i22 = i16;
                    textStyle3 = textStyleM22446a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6998b(Composer composer2, int i24) {
                            ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6998b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i13 = i3;
            i15 = i6 & 32;
            if (i15 != 0) {
                i7 |= 196608;
                i16 = i4;
            } else {
                i16 = i4;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 64;
            if (i18 != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i7 |= i19;
            }
            if ((i6 & 128) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i7 |= i20;
            }
            if ((4793491 & i7) == 4793490) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion117 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j115 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion117, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function1110 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j115, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function1110;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion118 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j116 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion118, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function1111 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j116, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function1111;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6998b(Composer composer2, int i24) {
                        ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6998b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        z3 = z2;
        i12 = i6 & 16;
        if (i12 != 0) {
            if ((i5 & 24576) == 0) {
                i13 = i3;
                if (composerMo14944y.mo14940u(i13)) {
                    i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i14 = Segment.SIZE;
                }
                i7 |= i14;
            }
            i15 = i6 & 32;
            if (i15 != 0) {
                i7 |= 196608;
                i16 = i4;
            } else {
                i16 = i4;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 64;
            if (i18 != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i7 |= i19;
            }
            if ((i6 & 128) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i7 |= i20;
            }
            if ((4793491 & i7) == 4793490) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion119 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j117 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion119, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function1112 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j117, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function1112;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle2;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i12 != 0) {
                    iM23501a = TextOverflow.INSTANCE.m23501a();
                } else {
                    iM23501a = i13;
                }
                if (i15 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        /* JADX INFO: renamed from: b */
                        public final void m6996b(TextLayoutResult textLayoutResult) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6996b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function3 = function1;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                Modifier.Companion companion1110 = Modifier.INSTANCE;
                if ((i7 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierMo2732j118 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion1110, function2, (Function2) objMo14909L2));
                if ((i7 & 3670016) == 1048576) {
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6997b(TextLayoutResult textLayoutResult) {
                            mutableState.setValue(textLayoutResult);
                            function3.invoke(textLayoutResult);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6997b((TextLayoutResult) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Function1 function1113 = function3;
                BasicTextKt.m6963d(annotatedString, modifierMo2732j118, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z4;
                i21 = iM23501a;
                function4 = function1113;
                modifier3 = modifier2;
                i22 = i16;
                textStyle3 = textStyleM22446a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6998b(Composer composer2, int i24) {
                        ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6998b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 24576;
        i13 = i3;
        i15 = i6 & 32;
        if (i15 != 0) {
            i7 |= 196608;
            i16 = i4;
        } else {
            i16 = i4;
            if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i16)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
        }
        i18 = i6 & 64;
        if (i18 != 0) {
            i7 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i19 = 524288;
            }
            i7 |= i19;
        }
        if ((i6 & 128) != 0) {
            i7 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i7 |= i20;
        }
        if ((4793491 & i7) == 4793490) {
            if (i23 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i8 != 0) {
                textStyleM22446a = TextStyle.INSTANCE.m22446a();
            } else {
                textStyleM22446a = textStyle2;
            }
            if (i10 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i12 != 0) {
                iM23501a = TextOverflow.INSTANCE.m23501a();
            } else {
                iM23501a = i13;
            }
            if (i15 != 0) {
                i16 = Integer.MAX_VALUE;
            }
            if (i18 != 0) {
                function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                    /* JADX INFO: renamed from: b */
                    public final void m6996b(TextLayoutResult textLayoutResult) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6996b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
            } else {
                function3 = function1;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            Modifier.Companion companion1111 = Modifier.INSTANCE;
            if ((i7 & 29360128) == 8388608) {
                z5 = true;
            } else {
                z5 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierMo2732j119 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion1111, function2, (Function2) objMo14909L2));
            if ((i7 & 3670016) == 1048576) {
            }
            objMo14909L3 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6997b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function3.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6997b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6997b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function3.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6997b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Function1 function1114 = function3;
            BasicTextKt.m6963d(annotatedString, modifierMo2732j119, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z4;
            i21 = iM23501a;
            function4 = function1114;
            modifier3 = modifier2;
            i22 = i16;
            textStyle3 = textStyleM22446a;
        } else {
            if (i23 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i8 != 0) {
                textStyleM22446a = TextStyle.INSTANCE.m22446a();
            } else {
                textStyleM22446a = textStyle2;
            }
            if (i10 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i12 != 0) {
                iM23501a = TextOverflow.INSTANCE.m23501a();
            } else {
                iM23501a = i13;
            }
            if (i15 != 0) {
                i16 = Integer.MAX_VALUE;
            }
            if (i18 != 0) {
                function3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                    /* JADX INFO: renamed from: b */
                    public final void m6996b(TextLayoutResult textLayoutResult) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6996b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
            } else {
                function3 = function1;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-246609449, i7, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            Modifier.Companion companion1112 = Modifier.INSTANCE;
            if ((i7 & 29360128) == 8388608) {
                z5 = true;
            } else {
                z5 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierMo2732j1110 = modifier2.mo2732j0(SuspendingPointerInputFilterKt.m19501d(companion1112, function2, (Function2) objMo14909L2));
            if ((i7 & 3670016) == 1048576) {
            }
            objMo14909L3 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6997b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function3.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6997b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6997b(TextLayoutResult textLayoutResult) {
                        mutableState.setValue(textLayoutResult);
                        function3.invoke(textLayoutResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6997b((TextLayoutResult) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Function1 function1115 = function3;
            BasicTextKt.m6963d(annotatedString, modifierMo2732j1110, textStyleM22446a, (Function1) objMo14909L3, iM23501a, z4, i16, 0, null, null, composerMo14944y, (58254 & i7) | (458752 & (i7 << 6)) | ((i7 << 3) & 3670016), 896);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z4;
            i21 = iM23501a;
            function4 = function1115;
            modifier3 = modifier2;
            i22 = i16;
            textStyle3 = textStyleM22446a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6998b(Composer composer2, int i24) {
                    ClickableTextKt.m6992b(annotatedString, modifier3, textStyle3, z7, i21, i22, function4, function2, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6998b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Integer m6993c(MutableState mutableState, long j3) {
        MultiParagraph multiParagraph;
        TextLayoutResult textLayoutResult = (TextLayoutResult) mutableState.getValue();
        if (textLayoutResult == null || (multiParagraph = textLayoutResult.getMultiParagraph()) == null) {
            return null;
        }
        if (!m6995e(multiParagraph, j3)) {
            multiParagraph = null;
        }
        if (multiParagraph != null) {
            return Integer.valueOf(multiParagraph.m22095u(j3));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m6995e(MultiParagraph multiParagraph, long j3) {
        float fM17462m = Offset.m17462m(j3);
        float fM17463n = Offset.m17463n(j3);
        return fM17462m > 0.0f && fM17463n >= 0.0f && fM17462m <= multiParagraph.getWidth() && fM17463n <= multiParagraph.getHeight();
    }
}

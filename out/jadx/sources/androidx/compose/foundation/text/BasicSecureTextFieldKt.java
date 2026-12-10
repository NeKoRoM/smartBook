package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.InputTransformationKt;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextObfuscationMode;
import androidx.compose.foundation.text.input.internal.CodepointTransformation;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.input.key.KeyEvent;
import androidx.compose.p005ui.input.key.KeyInputModifierKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.TextToolbar;
import androidx.compose.p005ui.platform.TextToolbarStatus;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÊ\u0001\u0010\"\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f28\b\u0002\u0010\u0017\u001a2\u0012\u0004\u0012\u00020\u000f\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000e¢\u0006\u0002\b\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a!\u0010%\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b%\u0010&\u001a\"\u0010)\u001a\u00020\u00152\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\u0002\b'H\u0003¢\u0006\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Landroidx/compose/foundation/text/input/InputTransformation;", "inputTransformation", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardOptions", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "onKeyboardAction", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "onTextLayout", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/ui/graphics/Brush;", "cursorBrush", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "decorator", "Landroidx/compose/foundation/text/input/TextObfuscationMode;", "textObfuscationMode", "", "textObfuscationCharacter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICLandroidx/compose/runtime/Composer;III)V", "next", "g", "(Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/InputTransformation;)Landroidx/compose/foundation/text/input/InputTransformation;", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BasicSecureTextFieldKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0129  */
    /* JADX WARN: Code duplicated, block: B:104:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0132  */
    /* JADX WARN: Code duplicated, block: B:109:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x013d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:115:0x014a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:118:0x0153  */
    /* JADX WARN: Code duplicated, block: B:120:0x0158  */
    /* JADX WARN: Code duplicated, block: B:123:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0163  */
    /* JADX WARN: Code duplicated, block: B:127:0x0169  */
    /* JADX WARN: Code duplicated, block: B:129:0x016f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0172  */
    /* JADX WARN: Code duplicated, block: B:134:0x017b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0180  */
    /* JADX WARN: Code duplicated, block: B:138:0x0184  */
    /* JADX WARN: Code duplicated, block: B:141:0x018d  */
    /* JADX WARN: Code duplicated, block: B:145:0x019b  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:162:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:171:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:174:0x0203  */
    /* JADX WARN: Code duplicated, block: B:175:0x0205  */
    /* JADX WARN: Code duplicated, block: B:177:0x0209  */
    /* JADX WARN: Code duplicated, block: B:178:0x0217  */
    /* JADX WARN: Code duplicated, block: B:180:0x021d  */
    /* JADX WARN: Code duplicated, block: B:181:0x021f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0223  */
    /* JADX WARN: Code duplicated, block: B:184:0x022a  */
    /* JADX WARN: Code duplicated, block: B:186:0x022e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0231  */
    /* JADX WARN: Code duplicated, block: B:190:0x0239  */
    /* JADX WARN: Code duplicated, block: B:193:0x0259  */
    /* JADX WARN: Code duplicated, block: B:196:0x026f  */
    /* JADX WARN: Code duplicated, block: B:198:0x0275  */
    /* JADX WARN: Code duplicated, block: B:201:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:208:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:211:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:213:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:215:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:216:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:218:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:223:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:224:0x0304  */
    /* JADX WARN: Code duplicated, block: B:227:0x033d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0355  */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    /* JADX INFO: renamed from: b */
    public static final void m6899b(final TextFieldState textFieldState, Modifier modifier, boolean z2, InputTransformation inputTransformation, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActionHandler keyboardActionHandler, Function2 function2, MutableInteractionSource mutableInteractionSource, Brush brush, TextFieldDecorator textFieldDecorator, int i3, char c3, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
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
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean zMo14911N;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Modifier modifier2;
        boolean z3;
        InputTransformation inputTransformation2;
        TextStyle textStyleM22446a;
        KeyboardOptions keyboardOptionsM7122b;
        KeyboardActionHandler keyboardActionHandler2;
        Function2 function3;
        MutableInteractionSource mutableInteractionSource2;
        Brush solidColor;
        TextFieldDecorator textFieldDecorator2;
        int iM7528b;
        char c4;
        final State stateM15832o;
        Object objMo14909L;
        Composer.Companion companion;
        final SecureTextFieldController secureTextFieldController;
        boolean zMo14911N2;
        Object objMo14909L2;
        TextObfuscationMode.Companion companion2;
        final boolean zM7523e;
        boolean zMo14938s;
        Object objMo14909L3;
        boolean z4;
        Object objMo14909L4;
        CodepointTransformation codepointTransformation;
        Modifier focusChangeModifier;
        final char c5;
        final int i31;
        final Function2 function4;
        final MutableInteractionSource mutableInteractionSource3;
        final Brush brush2;
        final TextFieldDecorator textFieldDecorator3;
        final InputTransformation inputTransformation3;
        final TextStyle textStyle2;
        final KeyboardOptions keyboardOptions2;
        final boolean z5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1399310985);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (composerMo14944y.mo14935p(textFieldState) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i32 = i6 & 2;
        if (i32 == 0) {
            if ((i4 & 48) == 0) {
                i7 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14938s(z2)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i7 |= i9;
                }
                i10 = i6 & 8;
                if (i10 != 0) {
                    if ((i4 & 3072) == 0) {
                        if (composerMo14944y.mo14935p(inputTransformation)) {
                            i11 = C13781a.f101803n;
                        } else {
                            i11 = 1024;
                        }
                        i7 |= i11;
                    }
                    i12 = i6 & 16;
                    if (i12 != 0) {
                        if ((i4 & 24576) == 0) {
                            if (composerMo14944y.mo14935p(textStyle)) {
                                i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i13 = Segment.SIZE;
                            }
                            i7 |= i13;
                        }
                        i14 = i6 & 32;
                        if (i14 != 0) {
                            i7 |= 196608;
                        } else if ((i4 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(keyboardOptions)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i7 |= i15;
                        }
                        i16 = i6 & 64;
                        if (i16 != 0) {
                            i7 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                                i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i17 = 524288;
                            }
                            i7 |= i17;
                        }
                        i18 = i6 & 128;
                        if (i18 != 0) {
                            i7 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function2)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i7 |= i19;
                        }
                        i20 = i6 & 256;
                        if (i20 != 0) {
                            i7 |= 100663296;
                        } else if ((i4 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i21 = 67108864;
                            } else {
                                i21 = 33554432;
                            }
                            i7 |= i21;
                        }
                        i22 = i6 & 512;
                        if (i22 != 0) {
                            i7 |= DriveFile.MODE_READ_WRITE;
                        } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14935p(brush)) {
                                i23 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i23 = DriveFile.MODE_READ_ONLY;
                            }
                            i7 |= i23;
                        }
                        i24 = i6 & 1024;
                        if (i24 != 0) {
                            i25 = i5 | 6;
                        } else if ((i5 & 6) == 0) {
                            if ((i5 & 8) == 0) {
                                zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                            } else {
                                zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                            }
                            if (zMo14911N) {
                                i26 = 4;
                            } else {
                                i26 = 2;
                            }
                            i25 = i5 | i26;
                        } else {
                            i25 = i5;
                        }
                        i27 = i6 & C13781a.f101803n;
                        if (i27 != 0) {
                            i25 |= 48;
                        } else if ((i5 & 48) == 0) {
                            if (composerMo14944y.mo14940u(i3)) {
                                i28 = 32;
                            } else {
                                i28 = 16;
                            }
                            i25 |= i28;
                        }
                        i29 = i25;
                        i30 = i6 & 4096;
                        if (i30 != 0) {
                            if ((i5 & 384) == 0) {
                                i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                            }
                            if ((i7 & 306783379) != 306783378 && (i29 & 147) == 146 && composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14930k();
                                modifier2 = modifier;
                                z5 = z2;
                                inputTransformation3 = inputTransformation;
                                textStyle2 = textStyle;
                                keyboardOptions2 = keyboardOptions;
                                keyboardActionHandler2 = keyboardActionHandler;
                                function4 = function2;
                                mutableInteractionSource3 = mutableInteractionSource;
                                brush2 = brush;
                                textFieldDecorator3 = textFieldDecorator;
                                i31 = i3;
                                c5 = c3;
                            } else {
                                if (i32 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if (i10 != 0) {
                                    inputTransformation2 = null;
                                } else {
                                    inputTransformation2 = inputTransformation;
                                }
                                if (i12 != 0) {
                                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                                } else {
                                    textStyleM22446a = textStyle;
                                }
                                if (i14 != 0) {
                                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                                } else {
                                    keyboardOptionsM7122b = keyboardOptions;
                                }
                                if (i16 != 0) {
                                    keyboardActionHandler2 = null;
                                } else {
                                    keyboardActionHandler2 = keyboardActionHandler;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function2;
                                }
                                if (i20 != 0) {
                                    mutableInteractionSource2 = null;
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                                if (i22 != 0) {
                                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                                } else {
                                    solidColor = brush;
                                }
                                if (i24 != 0) {
                                    textFieldDecorator2 = null;
                                } else {
                                    textFieldDecorator2 = textFieldDecorator;
                                }
                                if (i27 != 0) {
                                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                                } else {
                                    iM7528b = i3;
                                }
                                if (i30 != 0) {
                                    c4 = 8226;
                                } else {
                                    c4 = c3;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                                }
                                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                                objMo14909L = composerMo14944y.mo14909L();
                                companion = Composer.INSTANCE;
                                if (objMo14909L == companion.m14946a()) {
                                    objMo14909L = new SecureTextFieldController(stateM15832o);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                                char c6 = c4;
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (zMo14911N2 || objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                                companion2 = TextObfuscationMode.INSTANCE;
                                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                                Boolean boolValueOf = Boolean.valueOf(zM7523e);
                                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                                objMo14909L3 = composerMo14944y.mo14909L();
                                if (zMo14938s || objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                    composerMo14944y.mo14902E(objMo14909L3);
                                }
                                EffectsKt.m15220e(boolValueOf, (Function2) objMo14909L3, composerMo14944y, 0);
                                z4 = (i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32;
                                objMo14909L4 = composerMo14944y.mo14909L();
                                if (z4 || objMo14909L4 == companion.m14946a()) {
                                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                            /* JADX INFO: renamed from: a */
                                            public final int mo7421a(int i33, int i34) {
                                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                            }
                                        };
                                    } else {
                                        codepointTransformation = null;
                                    }
                                    composerMo14944y.mo14902E(codepointTransformation);
                                    objMo14909L4 = codepointTransformation;
                                }
                                final CodepointTransformation codepointTransformation2 = (CodepointTransformation) objMo14909L4;
                                Modifier modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                    /* JADX INFO: renamed from: b */
                                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Boolean invoke() {
                                                return Boolean.FALSE;
                                            }
                                        }, 1, null);
                                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Boolean invoke() {
                                                return Boolean.FALSE;
                                            }
                                        }, 1, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m6907b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                if (zM7523e) {
                                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                                } else {
                                    focusChangeModifier = Modifier.INSTANCE;
                                }
                                final Modifier modifierMo2732j0 = modifierM21747c.mo2732j0(focusChangeModifier);
                                final boolean z6 = z3;
                                final InputTransformation inputTransformation4 = inputTransformation2;
                                final TextStyle textStyle3 = textStyleM22446a;
                                final KeyboardOptions keyboardOptions3 = keyboardOptionsM7122b;
                                final KeyboardActionHandler keyboardActionHandler3 = keyboardActionHandler2;
                                final Function2 function5 = function3;
                                final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                                final Brush brush3 = solidColor;
                                final TextFieldDecorator textFieldDecorator4 = textFieldDecorator2;
                                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m6905b(Composer composer2, int i33) {
                                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                        }
                                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j0, z6, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation4, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation4, textStyle3, keyboardOptions3, keyboardActionHandler3, TextFieldLineLimits.SingleLine.f10584b, function5, mutableInteractionSource4, brush3, codepointTransformation2, null, textFieldDecorator4, null, true, composer2, 100666368, 1572864, 40960);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m6905b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54), composerMo14944y, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                c5 = c6;
                                i31 = iM7528b;
                                function4 = function3;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                brush2 = solidColor;
                                textFieldDecorator3 = textFieldDecorator2;
                                inputTransformation3 = inputTransformation2;
                                textStyle2 = textStyleM22446a;
                                keyboardOptions2 = keyboardOptionsM7122b;
                                z5 = z3;
                            }
                            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                final Modifier modifier3 = modifier2;
                                final KeyboardActionHandler keyboardActionHandler4 = keyboardActionHandler2;
                                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m6906b(Composer composer2, int i33) {
                                        BasicSecureTextFieldKt.m6899b(textFieldState, modifier3, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler4, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m6906b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                        i29 |= 384;
                        if ((i7 & 306783379) != 306783378) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c7 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf2 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf2, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation3 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c2 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j1 = modifierM21747c2.mo2732j0(focusChangeModifier);
                            final boolean z7 = z3;
                            final InputTransformation inputTransformation5 = inputTransformation2;
                            final TextStyle textStyle4 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions4 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler5 = keyboardActionHandler2;
                            final Function2 function6 = function3;
                            final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                            final Brush brush4 = solidColor;
                            final TextFieldDecorator textFieldDecorator5 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1, z7, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation5, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation5, textStyle4, keyboardOptions4, keyboardActionHandler5, TextFieldLineLimits.SingleLine.f10584b, function6, mutableInteractionSource5, brush4, codepointTransformation3, null, textFieldDecorator5, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c7;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c8 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf3 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf3, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation4 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c3 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j2 = modifierM21747c3.mo2732j0(focusChangeModifier);
                            final boolean z8 = z3;
                            final InputTransformation inputTransformation6 = inputTransformation2;
                            final TextStyle textStyle5 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions5 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler6 = keyboardActionHandler2;
                            final Function2 function7 = function3;
                            final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                            final Brush brush5 = solidColor;
                            final TextFieldDecorator textFieldDecorator6 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j2, z8, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation6, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation6, textStyle5, keyboardOptions5, keyboardActionHandler6, TextFieldLineLimits.SingleLine.f10584b, function7, mutableInteractionSource6, brush5, codepointTransformation4, null, textFieldDecorator6, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c8;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier2;
                            final KeyboardActionHandler keyboardActionHandler7 = keyboardActionHandler2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6906b(Composer composer2, int i33) {
                                    BasicSecureTextFieldKt.m6899b(textFieldState, modifier4, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler7, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6906b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i7 |= 24576;
                    i14 = i6 & 32;
                    if (i14 != 0) {
                        i7 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(keyboardOptions)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 64;
                    if (i16 != 0) {
                        i7 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                            i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i7 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                    i20 = i6 & 256;
                    if (i20 != 0) {
                        i7 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i6 & 512;
                    if (i22 != 0) {
                        i7 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(brush)) {
                            i23 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i23 = DriveFile.MODE_READ_ONLY;
                        }
                        i7 |= i23;
                    }
                    i24 = i6 & 1024;
                    if (i24 != 0) {
                        i25 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                        } else {
                            zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                        }
                        if (zMo14911N) {
                            i26 = 4;
                        } else {
                            i26 = 2;
                        }
                        i25 = i5 | i26;
                    } else {
                        i25 = i5;
                    }
                    i27 = i6 & C13781a.f101803n;
                    if (i27 != 0) {
                        i25 |= 48;
                    } else if ((i5 & 48) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i25 |= i28;
                    }
                    i29 = i25;
                    i30 = i6 & 4096;
                    if (i30 != 0) {
                        if ((i5 & 384) == 0) {
                            i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c9 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf4 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf4, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation5 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c4 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j3 = modifierM21747c4.mo2732j0(focusChangeModifier);
                            final boolean z9 = z3;
                            final InputTransformation inputTransformation7 = inputTransformation2;
                            final TextStyle textStyle6 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions6 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler8 = keyboardActionHandler2;
                            final Function2 function8 = function3;
                            final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                            final Brush brush6 = solidColor;
                            final TextFieldDecorator textFieldDecorator7 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j3, z9, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation7, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation7, textStyle6, keyboardOptions6, keyboardActionHandler8, TextFieldLineLimits.SingleLine.f10584b, function8, mutableInteractionSource7, brush6, codepointTransformation5, null, textFieldDecorator7, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c9;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c10 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf5 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf5, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation6 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c5 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j4 = modifierM21747c5.mo2732j0(focusChangeModifier);
                            final boolean z10 = z3;
                            final InputTransformation inputTransformation8 = inputTransformation2;
                            final TextStyle textStyle7 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions7 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler9 = keyboardActionHandler2;
                            final Function2 function9 = function3;
                            final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                            final Brush brush7 = solidColor;
                            final TextFieldDecorator textFieldDecorator8 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j4, z10, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation8, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation8, textStyle7, keyboardOptions7, keyboardActionHandler9, TextFieldLineLimits.SingleLine.f10584b, function9, mutableInteractionSource8, brush7, codepointTransformation6, null, textFieldDecorator8, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c10;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier5 = modifier2;
                            final KeyboardActionHandler keyboardActionHandler10 = keyboardActionHandler2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6906b(Composer composer2, int i33) {
                                    BasicSecureTextFieldKt.m6899b(textFieldState, modifier5, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler10, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6906b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i29 |= 384;
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c11 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf6 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf6, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation7 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c6 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j5 = modifierM21747c6.mo2732j0(focusChangeModifier);
                        final boolean z11 = z3;
                        final InputTransformation inputTransformation9 = inputTransformation2;
                        final TextStyle textStyle8 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions8 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler11 = keyboardActionHandler2;
                        final Function2 function10 = function3;
                        final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                        final Brush brush8 = solidColor;
                        final TextFieldDecorator textFieldDecorator9 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j5, z11, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation9, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation9, textStyle8, keyboardOptions8, keyboardActionHandler11, TextFieldLineLimits.SingleLine.f10584b, function10, mutableInteractionSource9, brush8, codepointTransformation7, null, textFieldDecorator9, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c11;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c12 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf7 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf7, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation8 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c7 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j6 = modifierM21747c7.mo2732j0(focusChangeModifier);
                        final boolean z12 = z3;
                        final InputTransformation inputTransformation10 = inputTransformation2;
                        final TextStyle textStyle9 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions9 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler12 = keyboardActionHandler2;
                        final Function2 function11 = function3;
                        final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                        final Brush brush9 = solidColor;
                        final TextFieldDecorator textFieldDecorator10 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j6, z12, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation10, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation10, textStyle9, keyboardOptions9, keyboardActionHandler12, TextFieldLineLimits.SingleLine.f10584b, function11, mutableInteractionSource10, brush9, codepointTransformation8, null, textFieldDecorator10, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c12;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler13 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier6, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler13, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 3072;
                i12 = i6 & 16;
                if (i12 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(textStyle)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i13 = Segment.SIZE;
                        }
                        i7 |= i13;
                    }
                    i14 = i6 & 32;
                    if (i14 != 0) {
                        i7 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(keyboardOptions)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 64;
                    if (i16 != 0) {
                        i7 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                            i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i7 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                    i20 = i6 & 256;
                    if (i20 != 0) {
                        i7 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i6 & 512;
                    if (i22 != 0) {
                        i7 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(brush)) {
                            i23 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i23 = DriveFile.MODE_READ_ONLY;
                        }
                        i7 |= i23;
                    }
                    i24 = i6 & 1024;
                    if (i24 != 0) {
                        i25 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                        } else {
                            zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                        }
                        if (zMo14911N) {
                            i26 = 4;
                        } else {
                            i26 = 2;
                        }
                        i25 = i5 | i26;
                    } else {
                        i25 = i5;
                    }
                    i27 = i6 & C13781a.f101803n;
                    if (i27 != 0) {
                        i25 |= 48;
                    } else if ((i5 & 48) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i25 |= i28;
                    }
                    i29 = i25;
                    i30 = i6 & 4096;
                    if (i30 != 0) {
                        if ((i5 & 384) == 0) {
                            i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c13 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf8 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf8, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation9 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c8 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j7 = modifierM21747c8.mo2732j0(focusChangeModifier);
                            final boolean z13 = z3;
                            final InputTransformation inputTransformation11 = inputTransformation2;
                            final TextStyle textStyle10 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions10 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler14 = keyboardActionHandler2;
                            final Function2 function12 = function3;
                            final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
                            final Brush brush10 = solidColor;
                            final TextFieldDecorator textFieldDecorator11 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j7, z13, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11, textStyle10, keyboardOptions10, keyboardActionHandler14, TextFieldLineLimits.SingleLine.f10584b, function12, mutableInteractionSource11, brush10, codepointTransformation9, null, textFieldDecorator11, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c13;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c14 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf9 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf9, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation10 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c9 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j8 = modifierM21747c9.mo2732j0(focusChangeModifier);
                            final boolean z14 = z3;
                            final InputTransformation inputTransformation12 = inputTransformation2;
                            final TextStyle textStyle11 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions11 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler15 = keyboardActionHandler2;
                            final Function2 function13 = function3;
                            final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource2;
                            final Brush brush11 = solidColor;
                            final TextFieldDecorator textFieldDecorator12 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j8, z14, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation12, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation12, textStyle11, keyboardOptions11, keyboardActionHandler15, TextFieldLineLimits.SingleLine.f10584b, function13, mutableInteractionSource12, brush11, codepointTransformation10, null, textFieldDecorator12, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c14;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier7 = modifier2;
                            final KeyboardActionHandler keyboardActionHandler16 = keyboardActionHandler2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6906b(Composer composer2, int i33) {
                                    BasicSecureTextFieldKt.m6899b(textFieldState, modifier7, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler16, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6906b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i29 |= 384;
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c15 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf10 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf10, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation11 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c10 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j9 = modifierM21747c10.mo2732j0(focusChangeModifier);
                        final boolean z15 = z3;
                        final InputTransformation inputTransformation13 = inputTransformation2;
                        final TextStyle textStyle12 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions12 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler17 = keyboardActionHandler2;
                        final Function2 function14 = function3;
                        final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource2;
                        final Brush brush12 = solidColor;
                        final TextFieldDecorator textFieldDecorator13 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j9, z15, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation13, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation13, textStyle12, keyboardOptions12, keyboardActionHandler17, TextFieldLineLimits.SingleLine.f10584b, function14, mutableInteractionSource13, brush12, codepointTransformation11, null, textFieldDecorator13, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c15;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c16 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf11 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf11, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation12 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c11 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j10 = modifierM21747c11.mo2732j0(focusChangeModifier);
                        final boolean z16 = z3;
                        final InputTransformation inputTransformation14 = inputTransformation2;
                        final TextStyle textStyle13 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions13 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler18 = keyboardActionHandler2;
                        final Function2 function15 = function3;
                        final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource2;
                        final Brush brush13 = solidColor;
                        final TextFieldDecorator textFieldDecorator14 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j10, z16, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation14, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation14, textStyle13, keyboardOptions13, keyboardActionHandler18, TextFieldLineLimits.SingleLine.f10584b, function15, mutableInteractionSource14, brush13, codepointTransformation12, null, textFieldDecorator14, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c16;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler19 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier8, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler19, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(keyboardOptions)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                if (i20 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 512;
                if (i22 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(brush)) {
                        i23 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i23 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i23;
                }
                i24 = i6 & 1024;
                if (i24 != 0) {
                    i25 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                    }
                    if (zMo14911N) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i5 | i26;
                } else {
                    i25 = i5;
                }
                i27 = i6 & C13781a.f101803n;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i6 & 4096;
                if (i30 != 0) {
                    if ((i5 & 384) == 0) {
                        i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c17 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf12 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf12, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation13 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c12 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j11 = modifierM21747c12.mo2732j0(focusChangeModifier);
                        final boolean z17 = z3;
                        final InputTransformation inputTransformation15 = inputTransformation2;
                        final TextStyle textStyle14 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions14 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler110 = keyboardActionHandler2;
                        final Function2 function16 = function3;
                        final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource2;
                        final Brush brush14 = solidColor;
                        final TextFieldDecorator textFieldDecorator15 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11, z17, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation15, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation15, textStyle14, keyboardOptions14, keyboardActionHandler110, TextFieldLineLimits.SingleLine.f10584b, function16, mutableInteractionSource15, brush14, codepointTransformation13, null, textFieldDecorator15, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c17;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c18 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf13 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf13, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation14 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c13 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j12 = modifierM21747c13.mo2732j0(focusChangeModifier);
                        final boolean z18 = z3;
                        final InputTransformation inputTransformation16 = inputTransformation2;
                        final TextStyle textStyle15 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions15 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler111 = keyboardActionHandler2;
                        final Function2 function17 = function3;
                        final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource2;
                        final Brush brush15 = solidColor;
                        final TextFieldDecorator textFieldDecorator16 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j12, z18, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation16, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation16, textStyle15, keyboardOptions15, keyboardActionHandler111, TextFieldLineLimits.SingleLine.f10584b, function17, mutableInteractionSource16, brush15, codepointTransformation14, null, textFieldDecorator16, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c18;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier9 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler112 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier9, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler112, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i29 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c19 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf14 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf14, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation15 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c14 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j13 = modifierM21747c14.mo2732j0(focusChangeModifier);
                    final boolean z19 = z3;
                    final InputTransformation inputTransformation17 = inputTransformation2;
                    final TextStyle textStyle16 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions16 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler113 = keyboardActionHandler2;
                    final Function2 function18 = function3;
                    final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource2;
                    final Brush brush16 = solidColor;
                    final TextFieldDecorator textFieldDecorator17 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j13, z19, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation17, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation17, textStyle16, keyboardOptions16, keyboardActionHandler113, TextFieldLineLimits.SingleLine.f10584b, function18, mutableInteractionSource17, brush16, codepointTransformation15, null, textFieldDecorator17, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c19;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c110 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf15 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf15, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation16 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c15 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j14 = modifierM21747c15.mo2732j0(focusChangeModifier);
                    final boolean z110 = z3;
                    final InputTransformation inputTransformation18 = inputTransformation2;
                    final TextStyle textStyle17 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions17 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler114 = keyboardActionHandler2;
                    final Function2 function19 = function3;
                    final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource2;
                    final Brush brush17 = solidColor;
                    final TextFieldDecorator textFieldDecorator18 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j14, z110, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation18, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation18, textStyle17, keyboardOptions17, keyboardActionHandler114, TextFieldLineLimits.SingleLine.f10584b, function19, mutableInteractionSource18, brush17, codepointTransformation16, null, textFieldDecorator18, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c110;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler115 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier10, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler115, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 384;
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i4 & 3072) == 0) {
                    if (composerMo14944y.mo14935p(inputTransformation)) {
                        i11 = C13781a.f101803n;
                    } else {
                        i11 = 1024;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 16;
                if (i12 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(textStyle)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i13 = Segment.SIZE;
                        }
                        i7 |= i13;
                    }
                    i14 = i6 & 32;
                    if (i14 != 0) {
                        i7 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(keyboardOptions)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 64;
                    if (i16 != 0) {
                        i7 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                            i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i7 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                    i20 = i6 & 256;
                    if (i20 != 0) {
                        i7 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i6 & 512;
                    if (i22 != 0) {
                        i7 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(brush)) {
                            i23 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i23 = DriveFile.MODE_READ_ONLY;
                        }
                        i7 |= i23;
                    }
                    i24 = i6 & 1024;
                    if (i24 != 0) {
                        i25 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                        } else {
                            zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                        }
                        if (zMo14911N) {
                            i26 = 4;
                        } else {
                            i26 = 2;
                        }
                        i25 = i5 | i26;
                    } else {
                        i25 = i5;
                    }
                    i27 = i6 & C13781a.f101803n;
                    if (i27 != 0) {
                        i25 |= 48;
                    } else if ((i5 & 48) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i25 |= i28;
                    }
                    i29 = i25;
                    i30 = i6 & 4096;
                    if (i30 != 0) {
                        if ((i5 & 384) == 0) {
                            i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c111 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf16 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf16, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation17 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c16 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j15 = modifierM21747c16.mo2732j0(focusChangeModifier);
                            final boolean z111 = z3;
                            final InputTransformation inputTransformation19 = inputTransformation2;
                            final TextStyle textStyle18 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions18 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler116 = keyboardActionHandler2;
                            final Function2 function110 = function3;
                            final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource2;
                            final Brush brush18 = solidColor;
                            final TextFieldDecorator textFieldDecorator19 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j15, z111, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation19, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation19, textStyle18, keyboardOptions18, keyboardActionHandler116, TextFieldLineLimits.SingleLine.f10584b, function110, mutableInteractionSource19, brush18, codepointTransformation17, null, textFieldDecorator19, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c111;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c112 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf17 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf17, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation18 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c17 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j16 = modifierM21747c17.mo2732j0(focusChangeModifier);
                            final boolean z112 = z3;
                            final InputTransformation inputTransformation110 = inputTransformation2;
                            final TextStyle textStyle19 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions19 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler117 = keyboardActionHandler2;
                            final Function2 function111 = function3;
                            final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource2;
                            final Brush brush19 = solidColor;
                            final TextFieldDecorator textFieldDecorator110 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j16, z112, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation110, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation110, textStyle19, keyboardOptions19, keyboardActionHandler117, TextFieldLineLimits.SingleLine.f10584b, function111, mutableInteractionSource110, brush19, codepointTransformation18, null, textFieldDecorator110, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c112;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier11 = modifier2;
                            final KeyboardActionHandler keyboardActionHandler118 = keyboardActionHandler2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6906b(Composer composer2, int i33) {
                                    BasicSecureTextFieldKt.m6899b(textFieldState, modifier11, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler118, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6906b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i29 |= 384;
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c113 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf18 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf18, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation19 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c18 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j17 = modifierM21747c18.mo2732j0(focusChangeModifier);
                        final boolean z113 = z3;
                        final InputTransformation inputTransformation111 = inputTransformation2;
                        final TextStyle textStyle110 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions110 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler119 = keyboardActionHandler2;
                        final Function2 function112 = function3;
                        final MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource2;
                        final Brush brush110 = solidColor;
                        final TextFieldDecorator textFieldDecorator111 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j17, z113, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111, textStyle110, keyboardOptions110, keyboardActionHandler119, TextFieldLineLimits.SingleLine.f10584b, function112, mutableInteractionSource111, brush110, codepointTransformation19, null, textFieldDecorator111, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c113;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c114 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf19 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf19, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation110 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c19 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j18 = modifierM21747c19.mo2732j0(focusChangeModifier);
                        final boolean z114 = z3;
                        final InputTransformation inputTransformation112 = inputTransformation2;
                        final TextStyle textStyle111 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions111 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler1110 = keyboardActionHandler2;
                        final Function2 function113 = function3;
                        final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource2;
                        final Brush brush111 = solidColor;
                        final TextFieldDecorator textFieldDecorator112 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j18, z114, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation112, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation112, textStyle111, keyboardOptions111, keyboardActionHandler1110, TextFieldLineLimits.SingleLine.f10584b, function113, mutableInteractionSource112, brush111, codepointTransformation110, null, textFieldDecorator112, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c114;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler1111 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier12, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1111, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(keyboardOptions)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                if (i20 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 512;
                if (i22 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(brush)) {
                        i23 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i23 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i23;
                }
                i24 = i6 & 1024;
                if (i24 != 0) {
                    i25 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                    }
                    if (zMo14911N) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i5 | i26;
                } else {
                    i25 = i5;
                }
                i27 = i6 & C13781a.f101803n;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i6 & 4096;
                if (i30 != 0) {
                    if ((i5 & 384) == 0) {
                        i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c115 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf110 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf110, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation111 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c110 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j19 = modifierM21747c110.mo2732j0(focusChangeModifier);
                        final boolean z115 = z3;
                        final InputTransformation inputTransformation113 = inputTransformation2;
                        final TextStyle textStyle112 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions112 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler1112 = keyboardActionHandler2;
                        final Function2 function114 = function3;
                        final MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource2;
                        final Brush brush112 = solidColor;
                        final TextFieldDecorator textFieldDecorator113 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j19, z115, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation113, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation113, textStyle112, keyboardOptions112, keyboardActionHandler1112, TextFieldLineLimits.SingleLine.f10584b, function114, mutableInteractionSource113, brush112, codepointTransformation111, null, textFieldDecorator113, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c115;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c116 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf111 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf111, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation112 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c111 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j110 = modifierM21747c111.mo2732j0(focusChangeModifier);
                        final boolean z116 = z3;
                        final InputTransformation inputTransformation114 = inputTransformation2;
                        final TextStyle textStyle113 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions113 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler1113 = keyboardActionHandler2;
                        final Function2 function115 = function3;
                        final MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource2;
                        final Brush brush113 = solidColor;
                        final TextFieldDecorator textFieldDecorator114 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j110, z116, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation114, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation114, textStyle113, keyboardOptions113, keyboardActionHandler1113, TextFieldLineLimits.SingleLine.f10584b, function115, mutableInteractionSource114, brush113, codepointTransformation112, null, textFieldDecorator114, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c116;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier13 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler1114 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier13, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1114, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i29 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c117 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf112 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf112, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation113 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c112 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j111 = modifierM21747c112.mo2732j0(focusChangeModifier);
                    final boolean z117 = z3;
                    final InputTransformation inputTransformation115 = inputTransformation2;
                    final TextStyle textStyle114 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions114 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler1115 = keyboardActionHandler2;
                    final Function2 function116 = function3;
                    final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource2;
                    final Brush brush114 = solidColor;
                    final TextFieldDecorator textFieldDecorator115 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111, z117, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation115, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation115, textStyle114, keyboardOptions114, keyboardActionHandler1115, TextFieldLineLimits.SingleLine.f10584b, function116, mutableInteractionSource115, brush114, codepointTransformation113, null, textFieldDecorator115, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c117;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c118 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf113 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf113, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation114 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c113 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j112 = modifierM21747c113.mo2732j0(focusChangeModifier);
                    final boolean z118 = z3;
                    final InputTransformation inputTransformation116 = inputTransformation2;
                    final TextStyle textStyle115 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions115 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler1116 = keyboardActionHandler2;
                    final Function2 function117 = function3;
                    final MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource2;
                    final Brush brush115 = solidColor;
                    final TextFieldDecorator textFieldDecorator116 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j112, z118, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation116, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation116, textStyle115, keyboardOptions115, keyboardActionHandler1116, TextFieldLineLimits.SingleLine.f10584b, function117, mutableInteractionSource116, brush115, codepointTransformation114, null, textFieldDecorator116, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c118;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler1117 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier14, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1117, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            i12 = i6 & 16;
            if (i12 != 0) {
                if ((i4 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(textStyle)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i13 = Segment.SIZE;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(keyboardOptions)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                if (i20 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 512;
                if (i22 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(brush)) {
                        i23 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i23 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i23;
                }
                i24 = i6 & 1024;
                if (i24 != 0) {
                    i25 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                    }
                    if (zMo14911N) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i5 | i26;
                } else {
                    i25 = i5;
                }
                i27 = i6 & C13781a.f101803n;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i6 & 4096;
                if (i30 != 0) {
                    if ((i5 & 384) == 0) {
                        i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c119 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf114 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf114, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation115 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c114 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j113 = modifierM21747c114.mo2732j0(focusChangeModifier);
                        final boolean z119 = z3;
                        final InputTransformation inputTransformation117 = inputTransformation2;
                        final TextStyle textStyle116 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions116 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler1118 = keyboardActionHandler2;
                        final Function2 function118 = function3;
                        final MutableInteractionSource mutableInteractionSource117 = mutableInteractionSource2;
                        final Brush brush116 = solidColor;
                        final TextFieldDecorator textFieldDecorator117 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j113, z119, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation117, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation117, textStyle116, keyboardOptions116, keyboardActionHandler1118, TextFieldLineLimits.SingleLine.f10584b, function118, mutableInteractionSource117, brush116, codepointTransformation115, null, textFieldDecorator117, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c119;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c1110 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf115 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf115, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation116 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c115 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j114 = modifierM21747c115.mo2732j0(focusChangeModifier);
                        final boolean z1110 = z3;
                        final InputTransformation inputTransformation118 = inputTransformation2;
                        final TextStyle textStyle117 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions117 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler1119 = keyboardActionHandler2;
                        final Function2 function119 = function3;
                        final MutableInteractionSource mutableInteractionSource118 = mutableInteractionSource2;
                        final Brush brush117 = solidColor;
                        final TextFieldDecorator textFieldDecorator118 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j114, z1110, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation118, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation118, textStyle117, keyboardOptions117, keyboardActionHandler1119, TextFieldLineLimits.SingleLine.f10584b, function119, mutableInteractionSource118, brush117, codepointTransformation116, null, textFieldDecorator118, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c1110;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier15 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler11110 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier15, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11110, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i29 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c1111 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf116 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf116, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation117 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c116 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j115 = modifierM21747c116.mo2732j0(focusChangeModifier);
                    final boolean z1111 = z3;
                    final InputTransformation inputTransformation119 = inputTransformation2;
                    final TextStyle textStyle118 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions118 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler11111 = keyboardActionHandler2;
                    final Function2 function1110 = function3;
                    final MutableInteractionSource mutableInteractionSource119 = mutableInteractionSource2;
                    final Brush brush118 = solidColor;
                    final TextFieldDecorator textFieldDecorator119 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j115, z1111, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation119, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation119, textStyle118, keyboardOptions118, keyboardActionHandler11111, TextFieldLineLimits.SingleLine.f10584b, function1110, mutableInteractionSource119, brush118, codepointTransformation117, null, textFieldDecorator119, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c1111;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c1112 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf117 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf117, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation118 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c117 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j116 = modifierM21747c117.mo2732j0(focusChangeModifier);
                    final boolean z1112 = z3;
                    final InputTransformation inputTransformation1110 = inputTransformation2;
                    final TextStyle textStyle119 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions119 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler11112 = keyboardActionHandler2;
                    final Function2 function1111 = function3;
                    final MutableInteractionSource mutableInteractionSource1110 = mutableInteractionSource2;
                    final Brush brush119 = solidColor;
                    final TextFieldDecorator textFieldDecorator1110 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j116, z1112, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1110, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1110, textStyle119, keyboardOptions119, keyboardActionHandler11112, TextFieldLineLimits.SingleLine.f10584b, function1111, mutableInteractionSource1110, brush119, codepointTransformation118, null, textFieldDecorator1110, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c1112;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler11113 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier16, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11113, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(keyboardOptions)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i7 |= i15;
            }
            i16 = i6 & 64;
            if (i16 != 0) {
                i7 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                    i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i17 = 524288;
                }
                i7 |= i17;
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
            i20 = i6 & 256;
            if (i20 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i6 & 512;
            if (i22 != 0) {
                i7 |= DriveFile.MODE_READ_WRITE;
            } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(brush)) {
                    i23 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i23 = DriveFile.MODE_READ_ONLY;
                }
                i7 |= i23;
            }
            i24 = i6 & 1024;
            if (i24 != 0) {
                i25 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                }
                if (zMo14911N) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i5 | i26;
            } else {
                i25 = i5;
            }
            i27 = i6 & C13781a.f101803n;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i5 & 48) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i6 & 4096;
            if (i30 != 0) {
                if ((i5 & 384) == 0) {
                    i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                }
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c1113 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf118 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf118, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation119 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c118 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j117 = modifierM21747c118.mo2732j0(focusChangeModifier);
                    final boolean z1113 = z3;
                    final InputTransformation inputTransformation1111 = inputTransformation2;
                    final TextStyle textStyle1110 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions1110 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler11114 = keyboardActionHandler2;
                    final Function2 function1112 = function3;
                    final MutableInteractionSource mutableInteractionSource1111 = mutableInteractionSource2;
                    final Brush brush1110 = solidColor;
                    final TextFieldDecorator textFieldDecorator1111 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j117, z1113, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111, textStyle1110, keyboardOptions1110, keyboardActionHandler11114, TextFieldLineLimits.SingleLine.f10584b, function1112, mutableInteractionSource1111, brush1110, codepointTransformation119, null, textFieldDecorator1111, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c1113;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c1114 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf119 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf119, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation1110 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c119 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j118 = modifierM21747c119.mo2732j0(focusChangeModifier);
                    final boolean z1114 = z3;
                    final InputTransformation inputTransformation1112 = inputTransformation2;
                    final TextStyle textStyle1111 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions1111 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler11115 = keyboardActionHandler2;
                    final Function2 function1113 = function3;
                    final MutableInteractionSource mutableInteractionSource1112 = mutableInteractionSource2;
                    final Brush brush1111 = solidColor;
                    final TextFieldDecorator textFieldDecorator1112 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j118, z1114, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1112, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1112, textStyle1111, keyboardOptions1111, keyboardActionHandler11115, TextFieldLineLimits.SingleLine.f10584b, function1113, mutableInteractionSource1112, brush1111, codepointTransformation1110, null, textFieldDecorator1112, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c1114;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler11116 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier17, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11116, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i29 |= 384;
            if ((i7 & 306783379) != 306783378) {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c1115 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf1110 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf1110, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation1111 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c1110 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j119 = modifierM21747c1110.mo2732j0(focusChangeModifier);
                final boolean z1115 = z3;
                final InputTransformation inputTransformation1113 = inputTransformation2;
                final TextStyle textStyle1112 = textStyleM22446a;
                final KeyboardOptions keyboardOptions1112 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler11117 = keyboardActionHandler2;
                final Function2 function1114 = function3;
                final MutableInteractionSource mutableInteractionSource1113 = mutableInteractionSource2;
                final Brush brush1112 = solidColor;
                final TextFieldDecorator textFieldDecorator1113 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j119, z1115, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1113, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1113, textStyle1112, keyboardOptions1112, keyboardActionHandler11117, TextFieldLineLimits.SingleLine.f10584b, function1114, mutableInteractionSource1113, brush1112, codepointTransformation1111, null, textFieldDecorator1113, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c1115;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            } else {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c1116 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf1111 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf1111, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation1112 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c1111 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j1110 = modifierM21747c1111.mo2732j0(focusChangeModifier);
                final boolean z1116 = z3;
                final InputTransformation inputTransformation1114 = inputTransformation2;
                final TextStyle textStyle1113 = textStyleM22446a;
                final KeyboardOptions keyboardOptions1113 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler11118 = keyboardActionHandler2;
                final Function2 function1115 = function3;
                final MutableInteractionSource mutableInteractionSource1114 = mutableInteractionSource2;
                final Brush brush1113 = solidColor;
                final TextFieldDecorator textFieldDecorator1114 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1110, z1116, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1114, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1114, textStyle1113, keyboardOptions1113, keyboardActionHandler11118, TextFieldLineLimits.SingleLine.f10584b, function1115, mutableInteractionSource1114, brush1113, codepointTransformation1112, null, textFieldDecorator1114, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c1116;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier2;
                final KeyboardActionHandler keyboardActionHandler11119 = keyboardActionHandler2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6906b(Composer composer2, int i33) {
                        BasicSecureTextFieldKt.m6899b(textFieldState, modifier18, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11119, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6906b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 48;
        i8 = i6 & 4;
        if (i8 != 0) {
            if ((i4 & 384) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i4 & 3072) == 0) {
                    if (composerMo14944y.mo14935p(inputTransformation)) {
                        i11 = C13781a.f101803n;
                    } else {
                        i11 = 1024;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 16;
                if (i12 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(textStyle)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i13 = Segment.SIZE;
                        }
                        i7 |= i13;
                    }
                    i14 = i6 & 32;
                    if (i14 != 0) {
                        i7 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(keyboardOptions)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 64;
                    if (i16 != 0) {
                        i7 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                            i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i7 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                    i20 = i6 & 256;
                    if (i20 != 0) {
                        i7 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i6 & 512;
                    if (i22 != 0) {
                        i7 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(brush)) {
                            i23 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i23 = DriveFile.MODE_READ_ONLY;
                        }
                        i7 |= i23;
                    }
                    i24 = i6 & 1024;
                    if (i24 != 0) {
                        i25 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                        } else {
                            zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                        }
                        if (zMo14911N) {
                            i26 = 4;
                        } else {
                            i26 = 2;
                        }
                        i25 = i5 | i26;
                    } else {
                        i25 = i5;
                    }
                    i27 = i6 & C13781a.f101803n;
                    if (i27 != 0) {
                        i25 |= 48;
                    } else if ((i5 & 48) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i25 |= i28;
                    }
                    i29 = i25;
                    i30 = i6 & 4096;
                    if (i30 != 0) {
                        if ((i5 & 384) == 0) {
                            i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c1117 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf1112 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf1112, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation1113 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c1112 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j1111 = modifierM21747c1112.mo2732j0(focusChangeModifier);
                            final boolean z1117 = z3;
                            final InputTransformation inputTransformation1115 = inputTransformation2;
                            final TextStyle textStyle1114 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions1114 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler111110 = keyboardActionHandler2;
                            final Function2 function1116 = function3;
                            final MutableInteractionSource mutableInteractionSource1115 = mutableInteractionSource2;
                            final Brush brush1114 = solidColor;
                            final TextFieldDecorator textFieldDecorator1115 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1111, z1117, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1115, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1115, textStyle1114, keyboardOptions1114, keyboardActionHandler111110, TextFieldLineLimits.SingleLine.f10584b, function1116, mutableInteractionSource1115, brush1114, codepointTransformation1113, null, textFieldDecorator1115, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c1117;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i10 != 0) {
                                inputTransformation2 = null;
                            } else {
                                inputTransformation2 = inputTransformation;
                            }
                            if (i12 != 0) {
                                textStyleM22446a = TextStyle.INSTANCE.m22446a();
                            } else {
                                textStyleM22446a = textStyle;
                            }
                            if (i14 != 0) {
                                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                            } else {
                                keyboardOptionsM7122b = keyboardOptions;
                            }
                            if (i16 != 0) {
                                keyboardActionHandler2 = null;
                            } else {
                                keyboardActionHandler2 = keyboardActionHandler;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i24 != 0) {
                                textFieldDecorator2 = null;
                            } else {
                                textFieldDecorator2 = textFieldDecorator;
                            }
                            if (i27 != 0) {
                                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                            } else {
                                iM7528b = i3;
                            }
                            if (i30 != 0) {
                                c4 = 8226;
                            } else {
                                c4 = c3;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new SecureTextFieldController(stateM15832o);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            secureTextFieldController = (SecureTextFieldController) objMo14909L;
                            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                            char c1118 = c4;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14911N2) {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                            companion2 = TextObfuscationMode.INSTANCE;
                            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                            Boolean boolValueOf1113 = Boolean.valueOf(zM7523e);
                            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14938s) {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            EffectsKt.m15220e(boolValueOf1113, (Function2) objMo14909L3, composerMo14944y, 0);
                            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (z4) {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            } else {
                                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                        /* JADX INFO: renamed from: a */
                                        public final int mo7421a(int i33, int i34) {
                                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                composerMo14944y.mo14902E(codepointTransformation);
                                objMo14909L4 = codepointTransformation;
                            }
                            final CodepointTransformation codepointTransformation1114 = (CodepointTransformation) objMo14909L4;
                            Modifier modifierM21747c1113 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.FALSE;
                                        }
                                    }, 1, null);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m6907b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (zM7523e) {
                                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = Modifier.INSTANCE;
                            }
                            final Modifier modifierMo2732j1112 = modifierM21747c1113.mo2732j0(focusChangeModifier);
                            final boolean z1118 = z3;
                            final InputTransformation inputTransformation1116 = inputTransformation2;
                            final TextStyle textStyle1115 = textStyleM22446a;
                            final KeyboardOptions keyboardOptions1115 = keyboardOptionsM7122b;
                            final KeyboardActionHandler keyboardActionHandler111111 = keyboardActionHandler2;
                            final Function2 function1117 = function3;
                            final MutableInteractionSource mutableInteractionSource1116 = mutableInteractionSource2;
                            final Brush brush1115 = solidColor;
                            final TextFieldDecorator textFieldDecorator1116 = textFieldDecorator2;
                            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6905b(Composer composer2, int i33) {
                                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                    }
                                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1112, z1118, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1116, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1116, textStyle1115, keyboardOptions1115, keyboardActionHandler111111, TextFieldLineLimits.SingleLine.f10584b, function1117, mutableInteractionSource1116, brush1115, codepointTransformation1114, null, textFieldDecorator1116, null, true, composer2, 100666368, 1572864, 40960);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6905b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            c5 = c1118;
                            i31 = iM7528b;
                            function4 = function3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = solidColor;
                            textFieldDecorator3 = textFieldDecorator2;
                            inputTransformation3 = inputTransformation2;
                            textStyle2 = textStyleM22446a;
                            keyboardOptions2 = keyboardOptionsM7122b;
                            z5 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier19 = modifier2;
                            final KeyboardActionHandler keyboardActionHandler111112 = keyboardActionHandler2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6906b(Composer composer2, int i33) {
                                    BasicSecureTextFieldKt.m6899b(textFieldState, modifier19, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler111112, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6906b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i29 |= 384;
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c1119 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf1114 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf1114, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation1115 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c1114 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j1113 = modifierM21747c1114.mo2732j0(focusChangeModifier);
                        final boolean z1119 = z3;
                        final InputTransformation inputTransformation1117 = inputTransformation2;
                        final TextStyle textStyle1116 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions1116 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler111113 = keyboardActionHandler2;
                        final Function2 function1118 = function3;
                        final MutableInteractionSource mutableInteractionSource1117 = mutableInteractionSource2;
                        final Brush brush1116 = solidColor;
                        final TextFieldDecorator textFieldDecorator1117 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1113, z1119, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1117, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1117, textStyle1116, keyboardOptions1116, keyboardActionHandler111113, TextFieldLineLimits.SingleLine.f10584b, function1118, mutableInteractionSource1117, brush1116, codepointTransformation1115, null, textFieldDecorator1117, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c1119;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c11110 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf1115 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf1115, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation1116 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c1115 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j1114 = modifierM21747c1115.mo2732j0(focusChangeModifier);
                        final boolean z11110 = z3;
                        final InputTransformation inputTransformation1118 = inputTransformation2;
                        final TextStyle textStyle1117 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions1117 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler111114 = keyboardActionHandler2;
                        final Function2 function1119 = function3;
                        final MutableInteractionSource mutableInteractionSource1118 = mutableInteractionSource2;
                        final Brush brush1117 = solidColor;
                        final TextFieldDecorator textFieldDecorator1118 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1114, z11110, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1118, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1118, textStyle1117, keyboardOptions1117, keyboardActionHandler111114, TextFieldLineLimits.SingleLine.f10584b, function1119, mutableInteractionSource1118, brush1117, codepointTransformation1116, null, textFieldDecorator1118, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c11110;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier110 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler111115 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier110, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler111115, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(keyboardOptions)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                if (i20 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 512;
                if (i22 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(brush)) {
                        i23 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i23 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i23;
                }
                i24 = i6 & 1024;
                if (i24 != 0) {
                    i25 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                    }
                    if (zMo14911N) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i5 | i26;
                } else {
                    i25 = i5;
                }
                i27 = i6 & C13781a.f101803n;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i6 & 4096;
                if (i30 != 0) {
                    if ((i5 & 384) == 0) {
                        i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c11111 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf1116 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf1116, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation1117 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c1116 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j1115 = modifierM21747c1116.mo2732j0(focusChangeModifier);
                        final boolean z11111 = z3;
                        final InputTransformation inputTransformation1119 = inputTransformation2;
                        final TextStyle textStyle1118 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions1118 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler111116 = keyboardActionHandler2;
                        final Function2 function11110 = function3;
                        final MutableInteractionSource mutableInteractionSource1119 = mutableInteractionSource2;
                        final Brush brush1118 = solidColor;
                        final TextFieldDecorator textFieldDecorator1119 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1115, z11111, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1119, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1119, textStyle1118, keyboardOptions1118, keyboardActionHandler111116, TextFieldLineLimits.SingleLine.f10584b, function11110, mutableInteractionSource1119, brush1118, codepointTransformation1117, null, textFieldDecorator1119, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c11111;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c11112 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf1117 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf1117, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation1118 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c1117 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j1116 = modifierM21747c1117.mo2732j0(focusChangeModifier);
                        final boolean z11112 = z3;
                        final InputTransformation inputTransformation11110 = inputTransformation2;
                        final TextStyle textStyle1119 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions1119 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler111117 = keyboardActionHandler2;
                        final Function2 function11111 = function3;
                        final MutableInteractionSource mutableInteractionSource11110 = mutableInteractionSource2;
                        final Brush brush1119 = solidColor;
                        final TextFieldDecorator textFieldDecorator11110 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1116, z11112, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11110, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11110, textStyle1119, keyboardOptions1119, keyboardActionHandler111117, TextFieldLineLimits.SingleLine.f10584b, function11111, mutableInteractionSource11110, brush1119, codepointTransformation1118, null, textFieldDecorator11110, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c11112;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier111 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler111118 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier111, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler111118, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i29 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c11113 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf1118 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf1118, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation1119 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c1118 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j1117 = modifierM21747c1118.mo2732j0(focusChangeModifier);
                    final boolean z11113 = z3;
                    final InputTransformation inputTransformation11111 = inputTransformation2;
                    final TextStyle textStyle11110 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions11110 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler111119 = keyboardActionHandler2;
                    final Function2 function11112 = function3;
                    final MutableInteractionSource mutableInteractionSource11111 = mutableInteractionSource2;
                    final Brush brush11110 = solidColor;
                    final TextFieldDecorator textFieldDecorator11111 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1117, z11113, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11111, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11111, textStyle11110, keyboardOptions11110, keyboardActionHandler111119, TextFieldLineLimits.SingleLine.f10584b, function11112, mutableInteractionSource11111, brush11110, codepointTransformation1119, null, textFieldDecorator11111, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c11113;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c11114 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf1119 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf1119, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation11110 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c1119 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j1118 = modifierM21747c1119.mo2732j0(focusChangeModifier);
                    final boolean z11114 = z3;
                    final InputTransformation inputTransformation11112 = inputTransformation2;
                    final TextStyle textStyle11111 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions11111 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler1111110 = keyboardActionHandler2;
                    final Function2 function11113 = function3;
                    final MutableInteractionSource mutableInteractionSource11112 = mutableInteractionSource2;
                    final Brush brush11111 = solidColor;
                    final TextFieldDecorator textFieldDecorator11112 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1118, z11114, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11112, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11112, textStyle11111, keyboardOptions11111, keyboardActionHandler1111110, TextFieldLineLimits.SingleLine.f10584b, function11113, mutableInteractionSource11112, brush11111, codepointTransformation11110, null, textFieldDecorator11112, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c11114;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier112 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler1111111 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier112, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1111111, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            i12 = i6 & 16;
            if (i12 != 0) {
                if ((i4 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(textStyle)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i13 = Segment.SIZE;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(keyboardOptions)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                if (i20 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 512;
                if (i22 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(brush)) {
                        i23 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i23 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i23;
                }
                i24 = i6 & 1024;
                if (i24 != 0) {
                    i25 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                    }
                    if (zMo14911N) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i5 | i26;
                } else {
                    i25 = i5;
                }
                i27 = i6 & C13781a.f101803n;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i6 & 4096;
                if (i30 != 0) {
                    if ((i5 & 384) == 0) {
                        i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c11115 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf11110 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf11110, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation11111 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c11110 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j1119 = modifierM21747c11110.mo2732j0(focusChangeModifier);
                        final boolean z11115 = z3;
                        final InputTransformation inputTransformation11113 = inputTransformation2;
                        final TextStyle textStyle11112 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions11112 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler1111112 = keyboardActionHandler2;
                        final Function2 function11114 = function3;
                        final MutableInteractionSource mutableInteractionSource11113 = mutableInteractionSource2;
                        final Brush brush11112 = solidColor;
                        final TextFieldDecorator textFieldDecorator11113 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1119, z11115, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11113, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11113, textStyle11112, keyboardOptions11112, keyboardActionHandler1111112, TextFieldLineLimits.SingleLine.f10584b, function11114, mutableInteractionSource11113, brush11112, codepointTransformation11111, null, textFieldDecorator11113, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c11115;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c11116 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf11111 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf11111, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation11112 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c11111 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j11110 = modifierM21747c11111.mo2732j0(focusChangeModifier);
                        final boolean z11116 = z3;
                        final InputTransformation inputTransformation11114 = inputTransformation2;
                        final TextStyle textStyle11113 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions11113 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler1111113 = keyboardActionHandler2;
                        final Function2 function11115 = function3;
                        final MutableInteractionSource mutableInteractionSource11114 = mutableInteractionSource2;
                        final Brush brush11113 = solidColor;
                        final TextFieldDecorator textFieldDecorator11114 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11110, z11116, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11114, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11114, textStyle11113, keyboardOptions11113, keyboardActionHandler1111113, TextFieldLineLimits.SingleLine.f10584b, function11115, mutableInteractionSource11114, brush11113, codepointTransformation11112, null, textFieldDecorator11114, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c11116;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier113 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler1111114 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier113, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1111114, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i29 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c11117 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf11112 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf11112, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation11113 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c11112 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j11111 = modifierM21747c11112.mo2732j0(focusChangeModifier);
                    final boolean z11117 = z3;
                    final InputTransformation inputTransformation11115 = inputTransformation2;
                    final TextStyle textStyle11114 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions11114 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler1111115 = keyboardActionHandler2;
                    final Function2 function11116 = function3;
                    final MutableInteractionSource mutableInteractionSource11115 = mutableInteractionSource2;
                    final Brush brush11114 = solidColor;
                    final TextFieldDecorator textFieldDecorator11115 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11111, z11117, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11115, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11115, textStyle11114, keyboardOptions11114, keyboardActionHandler1111115, TextFieldLineLimits.SingleLine.f10584b, function11116, mutableInteractionSource11115, brush11114, codepointTransformation11113, null, textFieldDecorator11115, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c11117;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c11118 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf11113 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf11113, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation11114 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c11113 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j11112 = modifierM21747c11113.mo2732j0(focusChangeModifier);
                    final boolean z11118 = z3;
                    final InputTransformation inputTransformation11116 = inputTransformation2;
                    final TextStyle textStyle11115 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions11115 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler1111116 = keyboardActionHandler2;
                    final Function2 function11117 = function3;
                    final MutableInteractionSource mutableInteractionSource11116 = mutableInteractionSource2;
                    final Brush brush11115 = solidColor;
                    final TextFieldDecorator textFieldDecorator11116 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11112, z11118, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11116, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11116, textStyle11115, keyboardOptions11115, keyboardActionHandler1111116, TextFieldLineLimits.SingleLine.f10584b, function11117, mutableInteractionSource11116, brush11115, codepointTransformation11114, null, textFieldDecorator11116, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c11118;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier114 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler1111117 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier114, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1111117, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(keyboardOptions)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i7 |= i15;
            }
            i16 = i6 & 64;
            if (i16 != 0) {
                i7 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                    i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i17 = 524288;
                }
                i7 |= i17;
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
            i20 = i6 & 256;
            if (i20 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i6 & 512;
            if (i22 != 0) {
                i7 |= DriveFile.MODE_READ_WRITE;
            } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(brush)) {
                    i23 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i23 = DriveFile.MODE_READ_ONLY;
                }
                i7 |= i23;
            }
            i24 = i6 & 1024;
            if (i24 != 0) {
                i25 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                }
                if (zMo14911N) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i5 | i26;
            } else {
                i25 = i5;
            }
            i27 = i6 & C13781a.f101803n;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i5 & 48) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i6 & 4096;
            if (i30 != 0) {
                if ((i5 & 384) == 0) {
                    i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                }
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c11119 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf11114 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf11114, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation11115 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c11114 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j11113 = modifierM21747c11114.mo2732j0(focusChangeModifier);
                    final boolean z11119 = z3;
                    final InputTransformation inputTransformation11117 = inputTransformation2;
                    final TextStyle textStyle11116 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions11116 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler1111118 = keyboardActionHandler2;
                    final Function2 function11118 = function3;
                    final MutableInteractionSource mutableInteractionSource11117 = mutableInteractionSource2;
                    final Brush brush11116 = solidColor;
                    final TextFieldDecorator textFieldDecorator11117 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11113, z11119, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11117, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11117, textStyle11116, keyboardOptions11116, keyboardActionHandler1111118, TextFieldLineLimits.SingleLine.f10584b, function11118, mutableInteractionSource11117, brush11116, codepointTransformation11115, null, textFieldDecorator11117, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c11119;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c111110 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf11115 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf11115, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation11116 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c11115 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j11114 = modifierM21747c11115.mo2732j0(focusChangeModifier);
                    final boolean z111110 = z3;
                    final InputTransformation inputTransformation11118 = inputTransformation2;
                    final TextStyle textStyle11117 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions11117 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler1111119 = keyboardActionHandler2;
                    final Function2 function11119 = function3;
                    final MutableInteractionSource mutableInteractionSource11118 = mutableInteractionSource2;
                    final Brush brush11117 = solidColor;
                    final TextFieldDecorator textFieldDecorator11118 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11114, z111110, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11118, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11118, textStyle11117, keyboardOptions11117, keyboardActionHandler1111119, TextFieldLineLimits.SingleLine.f10584b, function11119, mutableInteractionSource11118, brush11117, codepointTransformation11116, null, textFieldDecorator11118, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c111110;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier115 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler11111110 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier115, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11111110, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i29 |= 384;
            if ((i7 & 306783379) != 306783378) {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c111111 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf11116 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf11116, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation11117 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c11116 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j11115 = modifierM21747c11116.mo2732j0(focusChangeModifier);
                final boolean z111111 = z3;
                final InputTransformation inputTransformation11119 = inputTransformation2;
                final TextStyle textStyle11118 = textStyleM22446a;
                final KeyboardOptions keyboardOptions11118 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler11111111 = keyboardActionHandler2;
                final Function2 function111110 = function3;
                final MutableInteractionSource mutableInteractionSource11119 = mutableInteractionSource2;
                final Brush brush11118 = solidColor;
                final TextFieldDecorator textFieldDecorator11119 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11115, z111111, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation11119, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation11119, textStyle11118, keyboardOptions11118, keyboardActionHandler11111111, TextFieldLineLimits.SingleLine.f10584b, function111110, mutableInteractionSource11119, brush11118, codepointTransformation11117, null, textFieldDecorator11119, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c111111;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            } else {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c111112 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf11117 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf11117, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation11118 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c11117 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j11116 = modifierM21747c11117.mo2732j0(focusChangeModifier);
                final boolean z111112 = z3;
                final InputTransformation inputTransformation111110 = inputTransformation2;
                final TextStyle textStyle11119 = textStyleM22446a;
                final KeyboardOptions keyboardOptions11119 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler11111112 = keyboardActionHandler2;
                final Function2 function111111 = function3;
                final MutableInteractionSource mutableInteractionSource111110 = mutableInteractionSource2;
                final Brush brush11119 = solidColor;
                final TextFieldDecorator textFieldDecorator111110 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11116, z111112, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111110, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111110, textStyle11119, keyboardOptions11119, keyboardActionHandler11111112, TextFieldLineLimits.SingleLine.f10584b, function111111, mutableInteractionSource111110, brush11119, codepointTransformation11118, null, textFieldDecorator111110, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c111112;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier116 = modifier2;
                final KeyboardActionHandler keyboardActionHandler11111113 = keyboardActionHandler2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6906b(Composer composer2, int i33) {
                        BasicSecureTextFieldKt.m6899b(textFieldState, modifier116, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11111113, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6906b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        i10 = i6 & 8;
        if (i10 != 0) {
            if ((i4 & 3072) == 0) {
                if (composerMo14944y.mo14935p(inputTransformation)) {
                    i11 = C13781a.f101803n;
                } else {
                    i11 = 1024;
                }
                i7 |= i11;
            }
            i12 = i6 & 16;
            if (i12 != 0) {
                if ((i4 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(textStyle)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i13 = Segment.SIZE;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(keyboardOptions)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                if (i20 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 512;
                if (i22 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(brush)) {
                        i23 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i23 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i23;
                }
                i24 = i6 & 1024;
                if (i24 != 0) {
                    i25 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                    }
                    if (zMo14911N) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i5 | i26;
                } else {
                    i25 = i5;
                }
                i27 = i6 & C13781a.f101803n;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i6 & 4096;
                if (i30 != 0) {
                    if ((i5 & 384) == 0) {
                        i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c111113 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf11118 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf11118, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation11119 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c11118 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j11117 = modifierM21747c11118.mo2732j0(focusChangeModifier);
                        final boolean z111113 = z3;
                        final InputTransformation inputTransformation111111 = inputTransformation2;
                        final TextStyle textStyle111110 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions111110 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler11111114 = keyboardActionHandler2;
                        final Function2 function111112 = function3;
                        final MutableInteractionSource mutableInteractionSource111111 = mutableInteractionSource2;
                        final Brush brush111110 = solidColor;
                        final TextFieldDecorator textFieldDecorator111111 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11117, z111113, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111111, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111111, textStyle111110, keyboardOptions111110, keyboardActionHandler11111114, TextFieldLineLimits.SingleLine.f10584b, function111112, mutableInteractionSource111111, brush111110, codepointTransformation11119, null, textFieldDecorator111111, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c111113;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i10 != 0) {
                            inputTransformation2 = null;
                        } else {
                            inputTransformation2 = inputTransformation;
                        }
                        if (i12 != 0) {
                            textStyleM22446a = TextStyle.INSTANCE.m22446a();
                        } else {
                            textStyleM22446a = textStyle;
                        }
                        if (i14 != 0) {
                            keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                        } else {
                            keyboardOptionsM7122b = keyboardOptions;
                        }
                        if (i16 != 0) {
                            keyboardActionHandler2 = null;
                        } else {
                            keyboardActionHandler2 = keyboardActionHandler;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i22 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i24 != 0) {
                            textFieldDecorator2 = null;
                        } else {
                            textFieldDecorator2 = textFieldDecorator;
                        }
                        if (i27 != 0) {
                            iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                        } else {
                            iM7528b = i3;
                        }
                        if (i30 != 0) {
                            c4 = 8226;
                        } else {
                            c4 = c3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new SecureTextFieldController(stateM15832o);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        secureTextFieldController = (SecureTextFieldController) objMo14909L;
                        zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                        char c111114 = c4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14911N2) {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                        companion2 = TextObfuscationMode.INSTANCE;
                        zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                        Boolean boolValueOf11119 = Boolean.valueOf(zM7523e);
                        zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14938s) {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(boolValueOf11119, (Function2) objMo14909L3, composerMo14944y, 0);
                        if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (z4) {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        } else {
                            if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                                codepointTransformation = secureTextFieldController.getCodepointTransformation();
                            } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                                codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                    /* JADX INFO: renamed from: a */
                                    public final int mo7421a(int i33, int i34) {
                                        return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            composerMo14944y.mo14902E(codepointTransformation);
                            objMo14909L4 = codepointTransformation;
                        }
                        final CodepointTransformation codepointTransformation111110 = (CodepointTransformation) objMo14909L4;
                        Modifier modifierM21747c11119 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                                SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        return Boolean.FALSE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6907b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (zM7523e) {
                            focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = Modifier.INSTANCE;
                        }
                        final Modifier modifierMo2732j11118 = modifierM21747c11119.mo2732j0(focusChangeModifier);
                        final boolean z111114 = z3;
                        final InputTransformation inputTransformation111112 = inputTransformation2;
                        final TextStyle textStyle111111 = textStyleM22446a;
                        final KeyboardOptions keyboardOptions111111 = keyboardOptionsM7122b;
                        final KeyboardActionHandler keyboardActionHandler11111115 = keyboardActionHandler2;
                        final Function2 function111113 = function3;
                        final MutableInteractionSource mutableInteractionSource111112 = mutableInteractionSource2;
                        final Brush brush111111 = solidColor;
                        final TextFieldDecorator textFieldDecorator111112 = textFieldDecorator2;
                        m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6905b(Composer composer2, int i33) {
                                if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                                }
                                BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11118, z111114, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111112, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111112, textStyle111111, keyboardOptions111111, keyboardActionHandler11111115, TextFieldLineLimits.SingleLine.f10584b, function111113, mutableInteractionSource111112, brush111111, codepointTransformation111110, null, textFieldDecorator111112, null, true, composer2, 100666368, 1572864, 40960);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6905b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        c5 = c111114;
                        i31 = iM7528b;
                        function4 = function3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = solidColor;
                        textFieldDecorator3 = textFieldDecorator2;
                        inputTransformation3 = inputTransformation2;
                        textStyle2 = textStyleM22446a;
                        keyboardOptions2 = keyboardOptionsM7122b;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier117 = modifier2;
                        final KeyboardActionHandler keyboardActionHandler11111116 = keyboardActionHandler2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6906b(Composer composer2, int i33) {
                                BasicSecureTextFieldKt.m6899b(textFieldState, modifier117, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11111116, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6906b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i29 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c111115 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf111110 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf111110, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation111111 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c111110 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j11119 = modifierM21747c111110.mo2732j0(focusChangeModifier);
                    final boolean z111115 = z3;
                    final InputTransformation inputTransformation111113 = inputTransformation2;
                    final TextStyle textStyle111112 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions111112 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler11111117 = keyboardActionHandler2;
                    final Function2 function111114 = function3;
                    final MutableInteractionSource mutableInteractionSource111113 = mutableInteractionSource2;
                    final Brush brush111112 = solidColor;
                    final TextFieldDecorator textFieldDecorator111113 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j11119, z111115, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111113, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111113, textStyle111112, keyboardOptions111112, keyboardActionHandler11111117, TextFieldLineLimits.SingleLine.f10584b, function111114, mutableInteractionSource111113, brush111112, codepointTransformation111111, null, textFieldDecorator111113, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c111115;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c111116 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf111111 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf111111, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation111112 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c111111 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j111110 = modifierM21747c111111.mo2732j0(focusChangeModifier);
                    final boolean z111116 = z3;
                    final InputTransformation inputTransformation111114 = inputTransformation2;
                    final TextStyle textStyle111113 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions111113 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler11111118 = keyboardActionHandler2;
                    final Function2 function111115 = function3;
                    final MutableInteractionSource mutableInteractionSource111114 = mutableInteractionSource2;
                    final Brush brush111113 = solidColor;
                    final TextFieldDecorator textFieldDecorator111114 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111110, z111116, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111114, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111114, textStyle111113, keyboardOptions111113, keyboardActionHandler11111118, TextFieldLineLimits.SingleLine.f10584b, function111115, mutableInteractionSource111114, brush111113, codepointTransformation111112, null, textFieldDecorator111114, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c111116;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier118 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler11111119 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier118, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler11111119, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(keyboardOptions)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i7 |= i15;
            }
            i16 = i6 & 64;
            if (i16 != 0) {
                i7 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                    i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i17 = 524288;
                }
                i7 |= i17;
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
            i20 = i6 & 256;
            if (i20 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i6 & 512;
            if (i22 != 0) {
                i7 |= DriveFile.MODE_READ_WRITE;
            } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(brush)) {
                    i23 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i23 = DriveFile.MODE_READ_ONLY;
                }
                i7 |= i23;
            }
            i24 = i6 & 1024;
            if (i24 != 0) {
                i25 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                }
                if (zMo14911N) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i5 | i26;
            } else {
                i25 = i5;
            }
            i27 = i6 & C13781a.f101803n;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i5 & 48) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i6 & 4096;
            if (i30 != 0) {
                if ((i5 & 384) == 0) {
                    i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                }
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c111117 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf111112 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf111112, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation111113 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c111112 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j111111 = modifierM21747c111112.mo2732j0(focusChangeModifier);
                    final boolean z111117 = z3;
                    final InputTransformation inputTransformation111115 = inputTransformation2;
                    final TextStyle textStyle111114 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions111114 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler111111110 = keyboardActionHandler2;
                    final Function2 function111116 = function3;
                    final MutableInteractionSource mutableInteractionSource111115 = mutableInteractionSource2;
                    final Brush brush111114 = solidColor;
                    final TextFieldDecorator textFieldDecorator111115 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111111, z111117, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111115, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111115, textStyle111114, keyboardOptions111114, keyboardActionHandler111111110, TextFieldLineLimits.SingleLine.f10584b, function111116, mutableInteractionSource111115, brush111114, codepointTransformation111113, null, textFieldDecorator111115, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c111117;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c111118 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf111113 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf111113, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation111114 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c111113 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j111112 = modifierM21747c111113.mo2732j0(focusChangeModifier);
                    final boolean z111118 = z3;
                    final InputTransformation inputTransformation111116 = inputTransformation2;
                    final TextStyle textStyle111115 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions111115 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler111111111 = keyboardActionHandler2;
                    final Function2 function111117 = function3;
                    final MutableInteractionSource mutableInteractionSource111116 = mutableInteractionSource2;
                    final Brush brush111115 = solidColor;
                    final TextFieldDecorator textFieldDecorator111116 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111112, z111118, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111116, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111116, textStyle111115, keyboardOptions111115, keyboardActionHandler111111111, TextFieldLineLimits.SingleLine.f10584b, function111117, mutableInteractionSource111116, brush111115, codepointTransformation111114, null, textFieldDecorator111116, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c111118;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier119 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler111111112 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier119, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler111111112, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i29 |= 384;
            if ((i7 & 306783379) != 306783378) {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c111119 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf111114 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf111114, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation111115 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c111114 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j111113 = modifierM21747c111114.mo2732j0(focusChangeModifier);
                final boolean z111119 = z3;
                final InputTransformation inputTransformation111117 = inputTransformation2;
                final TextStyle textStyle111116 = textStyleM22446a;
                final KeyboardOptions keyboardOptions111116 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler111111113 = keyboardActionHandler2;
                final Function2 function111118 = function3;
                final MutableInteractionSource mutableInteractionSource111117 = mutableInteractionSource2;
                final Brush brush111116 = solidColor;
                final TextFieldDecorator textFieldDecorator111117 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111113, z111119, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111117, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111117, textStyle111116, keyboardOptions111116, keyboardActionHandler111111113, TextFieldLineLimits.SingleLine.f10584b, function111118, mutableInteractionSource111117, brush111116, codepointTransformation111115, null, textFieldDecorator111117, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c111119;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            } else {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c1111110 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf111115 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf111115, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation111116 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c111115 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j111114 = modifierM21747c111115.mo2732j0(focusChangeModifier);
                final boolean z1111110 = z3;
                final InputTransformation inputTransformation111118 = inputTransformation2;
                final TextStyle textStyle111117 = textStyleM22446a;
                final KeyboardOptions keyboardOptions111117 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler111111114 = keyboardActionHandler2;
                final Function2 function111119 = function3;
                final MutableInteractionSource mutableInteractionSource111118 = mutableInteractionSource2;
                final Brush brush111117 = solidColor;
                final TextFieldDecorator textFieldDecorator111118 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111114, z1111110, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111118, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111118, textStyle111117, keyboardOptions111117, keyboardActionHandler111111114, TextFieldLineLimits.SingleLine.f10584b, function111119, mutableInteractionSource111118, brush111117, codepointTransformation111116, null, textFieldDecorator111118, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c1111110;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1110 = modifier2;
                final KeyboardActionHandler keyboardActionHandler111111115 = keyboardActionHandler2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6906b(Composer composer2, int i33) {
                        BasicSecureTextFieldKt.m6899b(textFieldState, modifier1110, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler111111115, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6906b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        i12 = i6 & 16;
        if (i12 != 0) {
            if ((i4 & 24576) == 0) {
                if (composerMo14944y.mo14935p(textStyle)) {
                    i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i13 = Segment.SIZE;
                }
                i7 |= i13;
            }
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(keyboardOptions)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i7 |= i15;
            }
            i16 = i6 & 64;
            if (i16 != 0) {
                i7 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                    i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i17 = 524288;
                }
                i7 |= i17;
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
            i20 = i6 & 256;
            if (i20 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i6 & 512;
            if (i22 != 0) {
                i7 |= DriveFile.MODE_READ_WRITE;
            } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(brush)) {
                    i23 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i23 = DriveFile.MODE_READ_ONLY;
                }
                i7 |= i23;
            }
            i24 = i6 & 1024;
            if (i24 != 0) {
                i25 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
                }
                if (zMo14911N) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i5 | i26;
            } else {
                i25 = i5;
            }
            i27 = i6 & C13781a.f101803n;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i5 & 48) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i6 & 4096;
            if (i30 != 0) {
                if ((i5 & 384) == 0) {
                    i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
                }
                if ((i7 & 306783379) != 306783378) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c1111111 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf111116 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf111116, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation111117 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c111116 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j111115 = modifierM21747c111116.mo2732j0(focusChangeModifier);
                    final boolean z1111111 = z3;
                    final InputTransformation inputTransformation111119 = inputTransformation2;
                    final TextStyle textStyle111118 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions111118 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler111111116 = keyboardActionHandler2;
                    final Function2 function1111110 = function3;
                    final MutableInteractionSource mutableInteractionSource111119 = mutableInteractionSource2;
                    final Brush brush111118 = solidColor;
                    final TextFieldDecorator textFieldDecorator111119 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111115, z1111111, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation111119, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation111119, textStyle111118, keyboardOptions111118, keyboardActionHandler111111116, TextFieldLineLimits.SingleLine.f10584b, function1111110, mutableInteractionSource111119, brush111118, codepointTransformation111117, null, textFieldDecorator111119, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c1111111;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i10 != 0) {
                        inputTransformation2 = null;
                    } else {
                        inputTransformation2 = inputTransformation;
                    }
                    if (i12 != 0) {
                        textStyleM22446a = TextStyle.INSTANCE.m22446a();
                    } else {
                        textStyleM22446a = textStyle;
                    }
                    if (i14 != 0) {
                        keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                    } else {
                        keyboardOptionsM7122b = keyboardOptions;
                    }
                    if (i16 != 0) {
                        keyboardActionHandler2 = null;
                    } else {
                        keyboardActionHandler2 = keyboardActionHandler;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i22 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i24 != 0) {
                        textFieldDecorator2 = null;
                    } else {
                        textFieldDecorator2 = textFieldDecorator;
                    }
                    if (i27 != 0) {
                        iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                    } else {
                        iM7528b = i3;
                    }
                    if (i30 != 0) {
                        c4 = 8226;
                    } else {
                        c4 = c3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new SecureTextFieldController(stateM15832o);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    secureTextFieldController = (SecureTextFieldController) objMo14909L;
                    zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                    char c1111112 = c4;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N2) {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                    companion2 = TextObfuscationMode.INSTANCE;
                    zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                    Boolean boolValueOf111117 = Boolean.valueOf(zM7523e);
                    zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14938s) {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(boolValueOf111117, (Function2) objMo14909L3, composerMo14944y, 0);
                    if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z4) {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    } else {
                        if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                            codepointTransformation = secureTextFieldController.getCodepointTransformation();
                        } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                            codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                                @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                                /* JADX INFO: renamed from: a */
                                public final int mo7421a(int i33, int i34) {
                                    return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        composerMo14944y.mo14902E(codepointTransformation);
                        objMo14909L4 = codepointTransformation;
                    }
                    final CodepointTransformation codepointTransformation111118 = (CodepointTransformation) objMo14909L4;
                    Modifier modifierM21747c111117 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.FALSE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m6907b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (zM7523e) {
                        focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = Modifier.INSTANCE;
                    }
                    final Modifier modifierMo2732j111116 = modifierM21747c111117.mo2732j0(focusChangeModifier);
                    final boolean z1111112 = z3;
                    final InputTransformation inputTransformation1111110 = inputTransformation2;
                    final TextStyle textStyle111119 = textStyleM22446a;
                    final KeyboardOptions keyboardOptions111119 = keyboardOptionsM7122b;
                    final KeyboardActionHandler keyboardActionHandler111111117 = keyboardActionHandler2;
                    final Function2 function1111111 = function3;
                    final MutableInteractionSource mutableInteractionSource1111110 = mutableInteractionSource2;
                    final Brush brush111119 = solidColor;
                    final TextFieldDecorator textFieldDecorator1111110 = textFieldDecorator2;
                    m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6905b(Composer composer2, int i33) {
                            if ((i33 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                            }
                            BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111116, z1111112, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111110, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111110, textStyle111119, keyboardOptions111119, keyboardActionHandler111111117, TextFieldLineLimits.SingleLine.f10584b, function1111111, mutableInteractionSource1111110, brush111119, codepointTransformation111118, null, textFieldDecorator1111110, null, true, composer2, 100666368, 1572864, 40960);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6905b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    c5 = c1111112;
                    i31 = iM7528b;
                    function4 = function3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    brush2 = solidColor;
                    textFieldDecorator3 = textFieldDecorator2;
                    inputTransformation3 = inputTransformation2;
                    textStyle2 = textStyleM22446a;
                    keyboardOptions2 = keyboardOptionsM7122b;
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier1111 = modifier2;
                    final KeyboardActionHandler keyboardActionHandler111111118 = keyboardActionHandler2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6906b(Composer composer2, int i33) {
                            BasicSecureTextFieldKt.m6899b(textFieldState, modifier1111, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler111111118, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6906b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i29 |= 384;
            if ((i7 & 306783379) != 306783378) {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c1111113 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf111118 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf111118, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation111119 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c111118 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j111117 = modifierM21747c111118.mo2732j0(focusChangeModifier);
                final boolean z1111113 = z3;
                final InputTransformation inputTransformation1111111 = inputTransformation2;
                final TextStyle textStyle1111110 = textStyleM22446a;
                final KeyboardOptions keyboardOptions1111110 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler111111119 = keyboardActionHandler2;
                final Function2 function1111112 = function3;
                final MutableInteractionSource mutableInteractionSource1111111 = mutableInteractionSource2;
                final Brush brush1111110 = solidColor;
                final TextFieldDecorator textFieldDecorator1111111 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111117, z1111113, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111111, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111111, textStyle1111110, keyboardOptions1111110, keyboardActionHandler111111119, TextFieldLineLimits.SingleLine.f10584b, function1111112, mutableInteractionSource1111111, brush1111110, codepointTransformation111119, null, textFieldDecorator1111111, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c1111113;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            } else {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c1111114 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf111119 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf111119, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation1111110 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c111119 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j111118 = modifierM21747c111119.mo2732j0(focusChangeModifier);
                final boolean z1111114 = z3;
                final InputTransformation inputTransformation1111112 = inputTransformation2;
                final TextStyle textStyle1111111 = textStyleM22446a;
                final KeyboardOptions keyboardOptions1111111 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler1111111110 = keyboardActionHandler2;
                final Function2 function1111113 = function3;
                final MutableInteractionSource mutableInteractionSource1111112 = mutableInteractionSource2;
                final Brush brush1111111 = solidColor;
                final TextFieldDecorator textFieldDecorator1111112 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111118, z1111114, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111112, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111112, textStyle1111111, keyboardOptions1111111, keyboardActionHandler1111111110, TextFieldLineLimits.SingleLine.f10584b, function1111113, mutableInteractionSource1111112, brush1111111, codepointTransformation1111110, null, textFieldDecorator1111112, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c1111114;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1112 = modifier2;
                final KeyboardActionHandler keyboardActionHandler1111111111 = keyboardActionHandler2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6906b(Composer composer2, int i33) {
                        BasicSecureTextFieldKt.m6899b(textFieldState, modifier1112, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1111111111, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6906b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 24576;
        i14 = i6 & 32;
        if (i14 != 0) {
            i7 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (composerMo14944y.mo14935p(keyboardOptions)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i7 |= i15;
        }
        i16 = i6 & 64;
        if (i16 != 0) {
            i7 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(keyboardActionHandler)) {
                i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i17 = 524288;
            }
            i7 |= i17;
        }
        i18 = i6 & 128;
        if (i18 != 0) {
            i7 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i19 = 8388608;
            } else {
                i19 = 4194304;
            }
            i7 |= i19;
        }
        i20 = i6 & 256;
        if (i20 != 0) {
            i7 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i21 = 67108864;
            } else {
                i21 = 33554432;
            }
            i7 |= i21;
        }
        i22 = i6 & 512;
        if (i22 != 0) {
            i7 |= DriveFile.MODE_READ_WRITE;
        } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14935p(brush)) {
                i23 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i23 = DriveFile.MODE_READ_ONLY;
            }
            i7 |= i23;
        }
        i24 = i6 & 1024;
        if (i24 != 0) {
            i25 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if ((i5 & 8) == 0) {
                zMo14911N = composerMo14944y.mo14935p(textFieldDecorator);
            } else {
                zMo14911N = composerMo14944y.mo14911N(textFieldDecorator);
            }
            if (zMo14911N) {
                i26 = 4;
            } else {
                i26 = 2;
            }
            i25 = i5 | i26;
        } else {
            i25 = i5;
        }
        i27 = i6 & C13781a.f101803n;
        if (i27 != 0) {
            i25 |= 48;
        } else if ((i5 & 48) == 0) {
            if (composerMo14944y.mo14940u(i3)) {
                i28 = 32;
            } else {
                i28 = 16;
            }
            i25 |= i28;
        }
        i29 = i25;
        i30 = i6 & 4096;
        if (i30 != 0) {
            if ((i5 & 384) == 0) {
                i29 |= composerMo14944y.mo14942w(c3) ? 256 : 128;
            }
            if ((i7 & 306783379) != 306783378) {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c1111115 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf1111110 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf1111110, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation1111111 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c1111110 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j111119 = modifierM21747c1111110.mo2732j0(focusChangeModifier);
                final boolean z1111115 = z3;
                final InputTransformation inputTransformation1111113 = inputTransformation2;
                final TextStyle textStyle1111112 = textStyleM22446a;
                final KeyboardOptions keyboardOptions1111112 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler1111111112 = keyboardActionHandler2;
                final Function2 function1111114 = function3;
                final MutableInteractionSource mutableInteractionSource1111113 = mutableInteractionSource2;
                final Brush brush1111112 = solidColor;
                final TextFieldDecorator textFieldDecorator1111113 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j111119, z1111115, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111113, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111113, textStyle1111112, keyboardOptions1111112, keyboardActionHandler1111111112, TextFieldLineLimits.SingleLine.f10584b, function1111114, mutableInteractionSource1111113, brush1111112, codepointTransformation1111111, null, textFieldDecorator1111113, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c1111115;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            } else {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i10 != 0) {
                    inputTransformation2 = null;
                } else {
                    inputTransformation2 = inputTransformation;
                }
                if (i12 != 0) {
                    textStyleM22446a = TextStyle.INSTANCE.m22446a();
                } else {
                    textStyleM22446a = textStyle;
                }
                if (i14 != 0) {
                    keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
                } else {
                    keyboardOptionsM7122b = keyboardOptions;
                }
                if (i16 != 0) {
                    keyboardActionHandler2 = null;
                } else {
                    keyboardActionHandler2 = keyboardActionHandler;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i22 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
                } else {
                    solidColor = brush;
                }
                if (i24 != 0) {
                    textFieldDecorator2 = null;
                } else {
                    textFieldDecorator2 = textFieldDecorator;
                }
                if (i27 != 0) {
                    iM7528b = TextObfuscationMode.INSTANCE.m7528b();
                } else {
                    iM7528b = i3;
                }
                if (i30 != 0) {
                    c4 = 8226;
                } else {
                    c4 = c3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new SecureTextFieldController(stateM15832o);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                secureTextFieldController = (SecureTextFieldController) objMo14909L;
                zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
                char c1111116 = c4;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
                companion2 = TextObfuscationMode.INSTANCE;
                zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
                Boolean boolValueOf1111111 = Boolean.valueOf(zM7523e);
                zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14938s) {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(boolValueOf1111111, (Function2) objMo14909L3, composerMo14944y, 0);
                if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z4) {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                } else {
                    if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                        codepointTransformation = secureTextFieldController.getCodepointTransformation();
                    } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                        codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                            @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                            /* JADX INFO: renamed from: a */
                            public final int mo7421a(int i33, int i34) {
                                return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    composerMo14944y.mo14902E(codepointTransformation);
                    objMo14909L4 = codepointTransformation;
                }
                final CodepointTransformation codepointTransformation1111112 = (CodepointTransformation) objMo14909L4;
                Modifier modifierM21747c1111111 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m6907b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (zM7523e) {
                    focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
                } else {
                    focusChangeModifier = Modifier.INSTANCE;
                }
                final Modifier modifierMo2732j1111110 = modifierM21747c1111111.mo2732j0(focusChangeModifier);
                final boolean z1111116 = z3;
                final InputTransformation inputTransformation1111114 = inputTransformation2;
                final TextStyle textStyle1111113 = textStyleM22446a;
                final KeyboardOptions keyboardOptions1111113 = keyboardOptionsM7122b;
                final KeyboardActionHandler keyboardActionHandler1111111113 = keyboardActionHandler2;
                final Function2 function1111115 = function3;
                final MutableInteractionSource mutableInteractionSource1111114 = mutableInteractionSource2;
                final Brush brush1111113 = solidColor;
                final TextFieldDecorator textFieldDecorator1111114 = textFieldDecorator2;
                m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6905b(Composer composer2, int i33) {
                        if ((i33 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                        }
                        BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1111110, z1111116, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111114, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111114, textStyle1111113, keyboardOptions1111113, keyboardActionHandler1111111113, TextFieldLineLimits.SingleLine.f10584b, function1111115, mutableInteractionSource1111114, brush1111113, codepointTransformation1111112, null, textFieldDecorator1111114, null, true, composer2, 100666368, 1572864, 40960);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6905b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                c5 = c1111116;
                i31 = iM7528b;
                function4 = function3;
                mutableInteractionSource3 = mutableInteractionSource2;
                brush2 = solidColor;
                textFieldDecorator3 = textFieldDecorator2;
                inputTransformation3 = inputTransformation2;
                textStyle2 = textStyleM22446a;
                keyboardOptions2 = keyboardOptionsM7122b;
                z5 = z3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1113 = modifier2;
                final KeyboardActionHandler keyboardActionHandler1111111114 = keyboardActionHandler2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6906b(Composer composer2, int i33) {
                        BasicSecureTextFieldKt.m6899b(textFieldState, modifier1113, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1111111114, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6906b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i29 |= 384;
        if ((i7 & 306783379) != 306783378) {
            if (i32 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i8 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i10 != 0) {
                inputTransformation2 = null;
            } else {
                inputTransformation2 = inputTransformation;
            }
            if (i12 != 0) {
                textStyleM22446a = TextStyle.INSTANCE.m22446a();
            } else {
                textStyleM22446a = textStyle;
            }
            if (i14 != 0) {
                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
            } else {
                keyboardOptionsM7122b = keyboardOptions;
            }
            if (i16 != 0) {
                keyboardActionHandler2 = null;
            } else {
                keyboardActionHandler2 = keyboardActionHandler;
            }
            if (i18 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (i20 != 0) {
                mutableInteractionSource2 = null;
            } else {
                mutableInteractionSource2 = mutableInteractionSource;
            }
            if (i22 != 0) {
                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
            } else {
                solidColor = brush;
            }
            if (i24 != 0) {
                textFieldDecorator2 = null;
            } else {
                textFieldDecorator2 = textFieldDecorator;
            }
            if (i27 != 0) {
                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
            } else {
                iM7528b = i3;
            }
            if (i30 != 0) {
                c4 = 8226;
            } else {
                c4 = c3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
            }
            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new SecureTextFieldController(stateM15832o);
                composerMo14944y.mo14902E(objMo14909L);
            }
            secureTextFieldController = (SecureTextFieldController) objMo14909L;
            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
            char c1111117 = c4;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
            companion2 = TextObfuscationMode.INSTANCE;
            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
            Boolean boolValueOf1111112 = Boolean.valueOf(zM7523e);
            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14938s) {
                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            EffectsKt.m15220e(boolValueOf1111112, (Function2) objMo14909L3, composerMo14944y, 0);
            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
            }
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z4) {
                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                        /* JADX INFO: renamed from: a */
                        public final int mo7421a(int i33, int i34) {
                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                composerMo14944y.mo14902E(codepointTransformation);
                objMo14909L4 = codepointTransformation;
            } else {
                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                        /* JADX INFO: renamed from: a */
                        public final int mo7421a(int i33, int i34) {
                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                composerMo14944y.mo14902E(codepointTransformation);
                objMo14909L4 = codepointTransformation;
            }
            final CodepointTransformation codepointTransformation1111113 = (CodepointTransformation) objMo14909L4;
            Modifier modifierM21747c1111112 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                /* JADX INFO: renamed from: b */
                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.FALSE;
                        }
                    }, 1, null);
                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.FALSE;
                        }
                    }, 1, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m6907b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            });
            if (zM7523e) {
                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
            } else {
                focusChangeModifier = Modifier.INSTANCE;
            }
            final Modifier modifierMo2732j1111111 = modifierM21747c1111112.mo2732j0(focusChangeModifier);
            final boolean z1111117 = z3;
            final InputTransformation inputTransformation1111115 = inputTransformation2;
            final TextStyle textStyle1111114 = textStyleM22446a;
            final KeyboardOptions keyboardOptions1111114 = keyboardOptionsM7122b;
            final KeyboardActionHandler keyboardActionHandler1111111115 = keyboardActionHandler2;
            final Function2 function1111116 = function3;
            final MutableInteractionSource mutableInteractionSource1111115 = mutableInteractionSource2;
            final Brush brush1111114 = solidColor;
            final TextFieldDecorator textFieldDecorator1111115 = textFieldDecorator2;
            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6905b(Composer composer2, int i33) {
                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                    }
                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1111111, z1111117, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111115, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111115, textStyle1111114, keyboardOptions1111114, keyboardActionHandler1111111115, TextFieldLineLimits.SingleLine.f10584b, function1111116, mutableInteractionSource1111115, brush1111114, codepointTransformation1111113, null, textFieldDecorator1111115, null, true, composer2, 100666368, 1572864, 40960);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6905b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            c5 = c1111117;
            i31 = iM7528b;
            function4 = function3;
            mutableInteractionSource3 = mutableInteractionSource2;
            brush2 = solidColor;
            textFieldDecorator3 = textFieldDecorator2;
            inputTransformation3 = inputTransformation2;
            textStyle2 = textStyleM22446a;
            keyboardOptions2 = keyboardOptionsM7122b;
            z5 = z3;
        } else {
            if (i32 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i8 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i10 != 0) {
                inputTransformation2 = null;
            } else {
                inputTransformation2 = inputTransformation;
            }
            if (i12 != 0) {
                textStyleM22446a = TextStyle.INSTANCE.m22446a();
            } else {
                textStyleM22446a = textStyle;
            }
            if (i14 != 0) {
                keyboardOptionsM7122b = KeyboardOptions.INSTANCE.m7122b();
            } else {
                keyboardOptionsM7122b = keyboardOptions;
            }
            if (i16 != 0) {
                keyboardActionHandler2 = null;
            } else {
                keyboardActionHandler2 = keyboardActionHandler;
            }
            if (i18 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (i20 != 0) {
                mutableInteractionSource2 = null;
            } else {
                mutableInteractionSource2 = mutableInteractionSource;
            }
            if (i22 != 0) {
                solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
            } else {
                solidColor = brush;
            }
            if (i24 != 0) {
                textFieldDecorator2 = null;
            } else {
                textFieldDecorator2 = textFieldDecorator;
            }
            if (i27 != 0) {
                iM7528b = TextObfuscationMode.INSTANCE.m7528b();
            } else {
                iM7528b = i3;
            }
            if (i30 != 0) {
                c4 = 8226;
            } else {
                c4 = c3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1399310985, i7, i29, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
            }
            stateM15832o = SnapshotStateKt.m15832o(Character.valueOf(c4), composerMo14944y, (i29 >> 6) & 14);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new SecureTextFieldController(stateM15832o);
                composerMo14944y.mo14902E(objMo14909L);
            }
            secureTextFieldController = (SecureTextFieldController) objMo14909L;
            zMo14911N2 = composerMo14944y.mo14911N(secureTextFieldController);
            char c1111118 = c4;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15220e(secureTextFieldController, (Function2) objMo14909L2, composerMo14944y, 0);
            companion2 = TextObfuscationMode.INSTANCE;
            zM7523e = TextObfuscationMode.m7523e(iM7528b, companion2.m7528b());
            Boolean boolValueOf1111113 = Boolean.valueOf(zM7523e);
            zMo14938s = composerMo14944y.mo14938s(zM7523e) | composerMo14944y.mo14911N(secureTextFieldController);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14938s) {
                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(zM7523e, secureTextFieldController, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            EffectsKt.m15220e(boolValueOf1111113, (Function2) objMo14909L3, composerMo14944y, 0);
            if ((i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
            }
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z4) {
                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                        /* JADX INFO: renamed from: a */
                        public final int mo7421a(int i33, int i34) {
                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                composerMo14944y.mo14902E(codepointTransformation);
                objMo14909L4 = codepointTransformation;
            } else {
                if (TextObfuscationMode.m7523e(iM7528b, companion2.m7528b())) {
                    codepointTransformation = secureTextFieldController.getCodepointTransformation();
                } else if (TextObfuscationMode.m7523e(iM7528b, companion2.m7527a())) {
                    codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.a
                        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
                        /* JADX INFO: renamed from: a */
                        public final int mo7421a(int i33, int i34) {
                            return BasicSecureTextFieldKt.m6900c(stateM15832o, i33, i34);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                composerMo14944y.mo14902E(codepointTransformation);
                objMo14909L4 = codepointTransformation;
            }
            final CodepointTransformation codepointTransformation1111114 = (CodepointTransformation) objMo14909L4;
            Modifier modifierM21747c1111113 = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                /* JADX INFO: renamed from: b */
                public final void m6907b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21860M(semanticsPropertyReceiver);
                    SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.FALSE;
                        }
                    }, 1, null);
                    SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.FALSE;
                        }
                    }, 1, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m6907b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            });
            if (zM7523e) {
                focusChangeModifier = secureTextFieldController.getFocusChangeModifier();
            } else {
                focusChangeModifier = Modifier.INSTANCE;
            }
            final Modifier modifierMo2732j1111112 = modifierM21747c1111113.mo2732j0(focusChangeModifier);
            final boolean z1111118 = z3;
            final InputTransformation inputTransformation1111116 = inputTransformation2;
            final TextStyle textStyle1111115 = textStyleM22446a;
            final KeyboardOptions keyboardOptions1111115 = keyboardOptionsM7122b;
            final KeyboardActionHandler keyboardActionHandler1111111116 = keyboardActionHandler2;
            final Function2 function1111117 = function3;
            final MutableInteractionSource mutableInteractionSource1111116 = mutableInteractionSource2;
            final Brush brush1111115 = solidColor;
            final TextFieldDecorator textFieldDecorator1111116 = textFieldDecorator2;
            m6901d(ComposableLambdaKt.m16516e(2023988909, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6905b(Composer composer2, int i33) {
                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2023988909, i33, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
                    }
                    BasicTextFieldKt.m6915b(textFieldState, modifierMo2732j1111112, z1111118, false, zM7523e ? BasicSecureTextFieldKt.m6904g(inputTransformation1111116, secureTextFieldController.getPasswordInputTransformation()) : inputTransformation1111116, textStyle1111115, keyboardOptions1111115, keyboardActionHandler1111111116, TextFieldLineLimits.SingleLine.f10584b, function1111117, mutableInteractionSource1111116, brush1111115, codepointTransformation1111114, null, textFieldDecorator1111116, null, true, composer2, 100666368, 1572864, 40960);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6905b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            c5 = c1111118;
            i31 = iM7528b;
            function4 = function3;
            mutableInteractionSource3 = mutableInteractionSource2;
            brush2 = solidColor;
            textFieldDecorator3 = textFieldDecorator2;
            inputTransformation3 = inputTransformation2;
            textStyle2 = textStyleM22446a;
            keyboardOptions2 = keyboardOptionsM7122b;
            z5 = z3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier1114 = modifier2;
            final KeyboardActionHandler keyboardActionHandler1111111117 = keyboardActionHandler2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6906b(Composer composer2, int i33) {
                    BasicSecureTextFieldKt.m6899b(textFieldState, modifier1114, z5, inputTransformation3, textStyle2, keyboardOptions2, keyboardActionHandler1111111117, function4, mutableInteractionSource3, brush2, textFieldDecorator3, i31, c5, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6906b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final int m6900c(State state, int i3, int i4) {
        return ((Character) state.getValue()).charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m6901d(final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1085555050);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1085555050, i4, -1, "androidx.compose.foundation.text.DisableCutCopy (BasicSecureTextField.kt:310)");
            }
            final TextToolbar textToolbar = (TextToolbar) composerMo14944y.mo14900C(CompositionLocalsKt.m21170p());
            boolean zMo14935p = composerMo14944y.mo14935p(textToolbar);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new TextToolbar() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1

                    /* JADX INFO: renamed from: a */
                    private final /* synthetic */ TextToolbar f9576a;

                    {
                        this.f9576a = this.f9577b;
                    }

                    @Override // androidx.compose.p005ui.platform.TextToolbar
                    /* JADX INFO: renamed from: a */
                    public void mo6911a() {
                        this.f9576a.mo6911a();
                    }

                    @Override // androidx.compose.p005ui.platform.TextToolbar
                    /* JADX INFO: renamed from: b */
                    public void mo6912b(Rect rect, Function0 onCopyRequested, Function0 onPasteRequested, Function0 onCutRequested, Function0 onSelectAllRequested) {
                        this.f9577b.mo6912b(rect, null, onPasteRequested, null, onSelectAllRequested);
                    }

                    @Override // androidx.compose.p005ui.platform.TextToolbar
                    public TextToolbarStatus getStatus() {
                        return this.f9576a.getStatus();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CompositionLocalKt.m15169b(CompositionLocalsKt.m21170p().m15383d((BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1) objMo14909L), ComposableLambdaKt.m16516e(-1448819882, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6908b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1448819882, i5, -1, "androidx.compose.foundation.text.DisableCutCopy.<anonymous> (BasicSecureTextField.kt:332)");
                    }
                    Modifier modifierM19214b = KeyInputModifierKt.m19214b(Modifier.INSTANCE, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$1.1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m6909b(android.view.KeyEvent keyEvent) {
                            KeyCommand keyCommandMo7091a = KeyMapping_androidKt.m7094a().mo7091a(keyEvent);
                            return Boolean.valueOf(keyCommandMo7091a == KeyCommand.COPY || keyCommandMo7091a == KeyCommand.CUT);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m6909b(((KeyEvent) obj).getNativeKeyEvent());
                        }
                    });
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19214b);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function3.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6908b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6910b(Composer composer2, int i5) {
                    BasicSecureTextFieldKt.m6901d(function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6910b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final InputTransformation m6904g(InputTransformation inputTransformation, InputTransformation inputTransformation2) {
        if (inputTransformation == null) {
            return inputTransformation2;
        }
        return inputTransformation2 == null ? inputTransformation : InputTransformationKt.m7447a(inputTransformation, inputTransformation2);
    }
}

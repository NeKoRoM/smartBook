package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0016\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u001a\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d²\u0006\f\u0010\u001b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material/TabRowDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "thickness", "Landroidx/compose/ui/graphics/Color;", "color", "", "a", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "height", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/material/TabPosition;", "currentTabPosition", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/TabPosition;)Landroidx/compose/ui/Modifier;", "F", "getDividerThickness-D9Ej5fM", "()F", "DividerThickness", "c", "IndicatorHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ScrollableTabRowPadding", "currentTabWidth", "indicatorOffset", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TabRowDefaults {

    /* JADX INFO: renamed from: a */
    public static final TabRowDefaults f14846a = new TabRowDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float DividerThickness = C1840Dp.m23553h(1);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float IndicatorHeight = C1840Dp.m23553h(2);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float ScrollableTabRowPadding = C1840Dp.m23553h(52);

    private TabRowDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final void m10333a(Modifier modifier, float f3, long j3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        float f4;
        long jM17826l;
        final Modifier modifier3;
        final float f5;
        final long j4;
        Composer composerMo14944y = composer.mo14944y(910934799);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                f4 = f3;
                int i7 = composerMo14944y.mo14939t(f4) ? 32 : 16;
                i5 |= i7;
            } else {
                f4 = f3;
            }
            i5 |= i7;
        } else {
            f4 = f3;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                jM17826l = j3;
                int i8 = composerMo14944y.mo14941v(jM17826l) ? 256 : 128;
                i5 |= i8;
            } else {
                jM17826l = j3;
            }
            i5 |= i8;
        } else {
            jM17826l = j3;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            f5 = f4;
            j4 = jM17826l;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                modifier3 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i4 & 2) != 0) {
                    f5 = DividerThickness;
                    i5 &= -113;
                } else {
                    f5 = f4;
                }
                if ((i4 & 4) != 0) {
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
                modifier3 = modifier2;
                f5 = f4;
            }
            long j5 = jM17826l;
            int i9 = i5;
            j4 = j5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(910934799, i9, -1, "androidx.compose.material.TabRowDefaults.Divider (TabRow.kt:372)");
            }
            DividerKt.m9534a(modifier3, j4, f5, 0.0f, composerMo14944y, (i9 & 14) | ((i9 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i9 << 3) & 896), 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowDefaults$Divider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10338b(Composer composer2, int i10) {
                    this.f14850g.m10333a(modifier3, f5, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10338b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m10334b(Modifier modifier, float f3, long j3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        float f4;
        long value;
        final Modifier modifier3;
        final float f5;
        final long j4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1499002201);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                f4 = f3;
                int i7 = composerMo14944y.mo14939t(f4) ? 32 : 16;
                i5 |= i7;
            } else {
                f4 = f3;
            }
            i5 |= i7;
        } else {
            f4 = f3;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                value = j3;
                int i8 = composerMo14944y.mo14941v(value) ? 256 : 128;
                i5 |= i8;
            } else {
                value = j3;
            }
            i5 |= i8;
        } else {
            value = j3;
        }
        if ((i4 & 8) == 0) {
            if ((i3 & 3072) == 0) {
                i5 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        f5 = IndicatorHeight;
                        i5 &= -113;
                    } else {
                        f5 = f4;
                    }
                    if ((i4 & 4) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i5 &= -897;
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    modifier3 = modifier2;
                    f5 = f4;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1499002201, i5, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:389)");
                }
                BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), f5), value, null, 2, null), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                f5 = f4;
            }
            j4 = value;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowDefaults$Indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10339b(Composer composer2, int i9) {
                        this.f14856g.m10334b(modifier3, f5, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10339b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    f5 = IndicatorHeight;
                    i5 &= -113;
                } else {
                    f5 = f4;
                }
                if ((i4 & 4) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i5 &= -897;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    f5 = IndicatorHeight;
                    i5 &= -113;
                } else {
                    f5 = f4;
                }
                if ((i4 & 4) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i5 &= -897;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1499002201, i5, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:389)");
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), f5), value, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    f5 = IndicatorHeight;
                    i5 &= -113;
                } else {
                    f5 = f4;
                }
                if ((i4 & 4) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i5 &= -897;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    f5 = IndicatorHeight;
                    i5 &= -113;
                } else {
                    f5 = f4;
                }
                if ((i4 & 4) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i5 &= -897;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1499002201, i5, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:389)");
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), f5), value, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        j4 = value;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowDefaults$Indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10339b(Composer composer2, int i9) {
                    this.f14856g.m10334b(modifier3, f5, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10339b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m10335c() {
        return IndicatorHeight;
    }

    /* JADX INFO: renamed from: d */
    public final float m10336d() {
        return ScrollableTabRowPadding;
    }

    /* JADX INFO: renamed from: e */
    public final Modifier m10337e(Modifier modifier, final TabPosition tabPosition) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.TabRowDefaults$tabIndicatorOffset$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m10340b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("tabIndicatorOffset");
                inspectorInfo.m21306c(tabPosition);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10340b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new TabRowDefaults$tabIndicatorOffset$2(tabPosition));
    }
}

package androidx.compose.material3;

import androidx.compose.material3.tokens.PaletteTokens;
import androidx.compose.p005ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/material3/TonalPalette;", "a", "Landroidx/compose/material3/TonalPalette;", "getBaselineTonalPalette", "()Landroidx/compose/material3/TonalPalette;", "BaselineTonalPalette", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TonalPaletteKt {

    /* JADX INFO: renamed from: a */
    private static final TonalPalette f21824a;

    static {
        PaletteTokens paletteTokens = PaletteTokens.f23924a;
        long jM14509j = paletteTokens.m14509j();
        long jM14468E = paletteTokens.m14468E();
        long jM14466D = paletteTokens.m14466D();
        long jM14464C = paletteTokens.m14464C();
        long jM14462B = paletteTokens.m14462B();
        long jM14460A = paletteTokens.m14460A();
        long jM14541z = paletteTokens.m14541z();
        long jM14539y = paletteTokens.m14539y();
        long jM14537x = paletteTokens.m14537x();
        long jM14535w = paletteTokens.m14535w();
        long jM14533v = paletteTokens.m14533v();
        long jM14531u = paletteTokens.m14531u();
        long jM14527s = paletteTokens.m14527s();
        long jM14525r = paletteTokens.m14525r();
        long jM14521p = paletteTokens.m14521p();
        long jM14519o = paletteTokens.m14519o();
        long jM14517n = paletteTokens.m14517n();
        long jM14515m = paletteTokens.m14515m();
        long jM14513l = paletteTokens.m14513l();
        long jM14511k = paletteTokens.m14511k();
        long jM14507i = paletteTokens.m14507i();
        long jM14529t = paletteTokens.m14529t();
        long jM14523q = paletteTokens.m14523q();
        long jM14505h = paletteTokens.m14505h();
        long jM14472H = paletteTokens.m14472H();
        long jM14482R = paletteTokens.m14482R();
        long jM14481Q = paletteTokens.m14481Q();
        long jM14480P = paletteTokens.m14480P();
        long jM14479O = paletteTokens.m14479O();
        long jM14478N = paletteTokens.m14478N();
        long jM14477M = paletteTokens.m14477M();
        long jM14476L = paletteTokens.m14476L();
        long jM14475K = paletteTokens.m14475K();
        long jM14474J = paletteTokens.m14474J();
        long jM14473I = paletteTokens.m14473I();
        long jM14471G = paletteTokens.m14471G();
        long jM14470F = paletteTokens.m14470F();
        long jM14485U = paletteTokens.m14485U();
        long jM14500e0 = paletteTokens.m14500e0();
        long jM14498d0 = paletteTokens.m14498d0();
        long jM14496c0 = paletteTokens.m14496c0();
        long jM14494b0 = paletteTokens.m14494b0();
        long jM14492a0 = paletteTokens.m14492a0();
        long jM14490Z = paletteTokens.m14490Z();
        long jM14489Y = paletteTokens.m14489Y();
        long jM14488X = paletteTokens.m14488X();
        long jM14487W = paletteTokens.m14487W();
        long jM14486V = paletteTokens.m14486V();
        long jM14484T = paletteTokens.m14484T();
        long jM14483S = paletteTokens.m14483S();
        long jM14506h0 = paletteTokens.m14506h0();
        long jM14526r0 = paletteTokens.m14526r0();
        long jM14524q0 = paletteTokens.m14524q0();
        long jM14522p0 = paletteTokens.m14522p0();
        long jM14520o0 = paletteTokens.m14520o0();
        long jM14518n0 = paletteTokens.m14518n0();
        long jM14516m0 = paletteTokens.m14516m0();
        long jM14514l0 = paletteTokens.m14514l0();
        long jM14512k0 = paletteTokens.m14512k0();
        long jM14510j0 = paletteTokens.m14510j0();
        long jM14508i0 = paletteTokens.m14508i0();
        long jM14504g0 = paletteTokens.m14504g0();
        long jM14502f0 = paletteTokens.m14502f0();
        long jM14532u0 = paletteTokens.m14532u0();
        long jM14469E0 = paletteTokens.m14469E0();
        long jM14467D0 = paletteTokens.m14467D0();
        long jM14465C0 = paletteTokens.m14465C0();
        long jM14463B0 = paletteTokens.m14463B0();
        long jM14461A0 = paletteTokens.m14461A0();
        long jM14542z0 = paletteTokens.m14542z0();
        long jM14540y0 = paletteTokens.m14540y0();
        long jM14538x0 = paletteTokens.m14538x0();
        long jM14536w0 = paletteTokens.m14536w0();
        long jM14534v0 = paletteTokens.m14534v0();
        long jM14530t0 = paletteTokens.m14530t0();
        long jM14528s0 = paletteTokens.m14528s0();
        Color.Companion companion = Color.INSTANCE;
        f21824a = new TonalPalette(jM14509j, jM14468E, jM14466D, jM14464C, jM14462B, jM14460A, jM14541z, jM14539y, jM14537x, jM14535w, jM14533v, jM14531u, jM14527s, jM14525r, jM14521p, jM14519o, jM14517n, jM14515m, jM14513l, jM14511k, jM14507i, jM14529t, jM14523q, jM14505h, jM14472H, jM14482R, companion.m17842f(), companion.m17842f(), jM14481Q, companion.m17842f(), companion.m17842f(), jM14480P, companion.m17842f(), jM14479O, jM14478N, jM14477M, jM14476L, jM14475K, jM14474J, companion.m17842f(), companion.m17842f(), jM14473I, companion.m17842f(), companion.m17842f(), jM14471G, companion.m17842f(), companion.m17842f(), jM14470F, jM14485U, jM14500e0, jM14498d0, jM14496c0, jM14494b0, jM14492a0, jM14490Z, jM14489Y, jM14488X, jM14487W, jM14486V, jM14484T, jM14483S, jM14506h0, jM14526r0, jM14524q0, jM14522p0, jM14520o0, jM14518n0, jM14516m0, jM14514l0, jM14512k0, jM14510j0, jM14508i0, jM14504g0, jM14502f0, jM14532u0, jM14469E0, jM14467D0, jM14465C0, jM14463B0, jM14461A0, jM14542z0, jM14540y0, jM14538x0, jM14536w0, jM14534v0, jM14530t0, jM14528s0, null);
    }
}

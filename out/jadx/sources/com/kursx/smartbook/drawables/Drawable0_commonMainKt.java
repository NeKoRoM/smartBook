package com.kursx.smartbook.drawables;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ResourceItem;
import org.jetbrains.compose.resources.ThemeQualifier;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b,\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a\u000f\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\b\u001a\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\b\u001a\u000f\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\b\u001a\u000f\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\b\u001a\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\b\u001a\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\b\u001a\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\b\u001a\u000f\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\b\u001a\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\b\u001a\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\b\u001a\u000f\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\b\u001a\u000f\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\b\u001a\u000f\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\b\u001a\u000f\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\b\u001a\u000f\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\b\u001a\u000f\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\b\u001a\u000f\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\b\"\u0015\u0010 \u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u0015\u0010\"\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\"\u0015\u0010$\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001f\"\u0015\u0010&\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001f\"\u0015\u0010(\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b'\u0010\u001f\"\u0015\u0010*\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001f\"\u0015\u0010,\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b+\u0010\u001f\"\u0015\u0010.\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b-\u0010\u001f\"\u0015\u00100\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b/\u0010\u001f\"\u0015\u00102\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b1\u0010\u001f\"\u0015\u00104\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b3\u0010\u001f\"\u0015\u00106\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b5\u0010\u001f\"\u0015\u00108\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b7\u0010\u001f\"\u0015\u0010:\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b9\u0010\u001f\"\u0015\u0010<\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b;\u0010\u001f\"\u0015\u0010>\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b=\u0010\u001f\"\u0015\u0010@\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b?\u0010\u001f\"\u0015\u0010B\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bA\u0010\u001f\"\u0015\u0010D\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bC\u0010\u001f\"\u0015\u0010F\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bE\u0010\u001f\"\u0015\u0010H\u001a\u00020\u0002*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bG\u0010\u001f¨\u0006I"}, m150671d2 = {"", "", "Lorg/jetbrains/compose/resources/DrawableResource;", "map", "", "a", "(Ljava/util/Map;)V", "R", "()Lorg/jetbrains/compose/resources/DrawableResource;", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "U", "V", "W", "X", "Y", "Z", "a0", "b0", "c0", "d0", "e0", "f0", "g0", "h0", "i0", "j0", "k0", "l0", "Lcom/kursx/smartbook/drawables/Res$drawable;", "w", "(Lcom/kursx/smartbook/drawables/Res$drawable;)Lorg/jetbrains/compose/resources/DrawableResource;", "bg_feedback_item", "x", "ic_add_word", "y", "ic_back", "z", "ic_close", "A", "ic_close_dark", "B", "ic_expand", "C", "ic_feedback_example", "D", "ic_gmail", "E", "ic_google_play", "F", "ic_horizontal_scroll", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ic_next", "H", "ic_onboarding_language", "I", "ic_rate_star", "J", "ic_reading_mode", "K", "ic_reddit", "L", "ic_search_field", "M", "ic_small_next", "N", "ic_subscription", "O", "ic_telegram", "P", "ic_vertical_scroll", "Q", "ic_x", "drawables_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Drawable0_commonMainKt {
    /* JADX INFO: renamed from: A */
    public static final DrawableResource m102528A(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102507A();
    }

    /* JADX INFO: renamed from: B */
    public static final DrawableResource m102529B(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102508B();
    }

    /* JADX INFO: renamed from: C */
    public static final DrawableResource m102530C(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102509C();
    }

    /* JADX INFO: renamed from: D */
    public static final DrawableResource m102531D(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102510D();
    }

    /* JADX INFO: renamed from: E */
    public static final DrawableResource m102532E(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102511E();
    }

    /* JADX INFO: renamed from: F */
    public static final DrawableResource m102533F(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102512F();
    }

    /* JADX INFO: renamed from: G */
    public static final DrawableResource m102534G(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102513G();
    }

    /* JADX INFO: renamed from: H */
    public static final DrawableResource m102535H(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102514H();
    }

    /* JADX INFO: renamed from: I */
    public static final DrawableResource m102536I(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102515I();
    }

    /* JADX INFO: renamed from: J */
    public static final DrawableResource m102537J(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102516J();
    }

    /* JADX INFO: renamed from: K */
    public static final DrawableResource m102538K(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102517K();
    }

    /* JADX INFO: renamed from: L */
    public static final DrawableResource m102539L(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102518L();
    }

    /* JADX INFO: renamed from: M */
    public static final DrawableResource m102540M(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102519M();
    }

    /* JADX INFO: renamed from: N */
    public static final DrawableResource m102541N(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102520N();
    }

    /* JADX INFO: renamed from: O */
    public static final DrawableResource m102542O(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102521O();
    }

    /* JADX INFO: renamed from: P */
    public static final DrawableResource m102543P(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102522P();
    }

    /* JADX INFO: renamed from: Q */
    public static final DrawableResource m102544Q(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102523Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final DrawableResource m102545R() {
        return new DrawableResource("drawable:bg_feedback_item", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/bg_feedback_item.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final DrawableResource m102546S() {
        return new DrawableResource("drawable:ic_add_word", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_add_word.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_add_word.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final DrawableResource m102547T() {
        return new DrawableResource("drawable:ic_back", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_back.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final DrawableResource m102548U() {
        return new DrawableResource("drawable:ic_close", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_close.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final DrawableResource m102549V() {
        return new DrawableResource("drawable:ic_close_dark", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_close_dark.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final DrawableResource m102550W() {
        return new DrawableResource("drawable:ic_expand", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_expand.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_expand.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final DrawableResource m102551X() {
        return new DrawableResource("drawable:ic_feedback_example", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_feedback_example.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_feedback_example.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final DrawableResource m102552Y() {
        return new DrawableResource("drawable:ic_gmail", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_gmail.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_gmail.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final DrawableResource m102553Z() {
        return new DrawableResource("drawable:ic_google_play", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_google_play.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_google_play.xml", -1L, -1L)));
    }

    /* JADX INFO: renamed from: a */
    public static final void m102554a(Map map) {
        Intrinsics.m151744j(map, "map");
        CommonMainDrawable0 commonMainDrawable0 = CommonMainDrawable0.f109030a;
        map.put("bg_feedback_item", commonMainDrawable0.m102524w());
        map.put("ic_add_word", commonMainDrawable0.m102525x());
        map.put("ic_back", commonMainDrawable0.m102526y());
        map.put("ic_close", commonMainDrawable0.m102527z());
        map.put("ic_close_dark", commonMainDrawable0.m102507A());
        map.put("ic_expand", commonMainDrawable0.m102508B());
        map.put("ic_feedback_example", commonMainDrawable0.m102509C());
        map.put("ic_gmail", commonMainDrawable0.m102510D());
        map.put("ic_google_play", commonMainDrawable0.m102511E());
        map.put("ic_horizontal_scroll", commonMainDrawable0.m102512F());
        map.put("ic_next", commonMainDrawable0.m102513G());
        map.put("ic_onboarding_language", commonMainDrawable0.m102514H());
        map.put("ic_rate_star", commonMainDrawable0.m102515I());
        map.put("ic_reading_mode", commonMainDrawable0.m102516J());
        map.put("ic_reddit", commonMainDrawable0.m102517K());
        map.put("ic_search_field", commonMainDrawable0.m102518L());
        map.put("ic_small_next", commonMainDrawable0.m102519M());
        map.put("ic_subscription", commonMainDrawable0.m102520N());
        map.put("ic_telegram", commonMainDrawable0.m102521O());
        map.put("ic_vertical_scroll", commonMainDrawable0.m102522P());
        map.put("ic_x", commonMainDrawable0.m102523Q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final DrawableResource m102555a0() {
        return new DrawableResource("drawable:ic_horizontal_scroll", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_horizontal_scroll.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final DrawableResource m102557b0() {
        return new DrawableResource("drawable:ic_next", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_next.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final DrawableResource m102559c0() {
        return new DrawableResource("drawable:ic_onboarding_language", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_onboarding_language.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final DrawableResource m102561d0() {
        return new DrawableResource("drawable:ic_rate_star", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_rate_star.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final DrawableResource m102563e0() {
        return new DrawableResource("drawable:ic_reading_mode", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_reading_mode.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final DrawableResource m102565f0() {
        return new DrawableResource("drawable:ic_reddit", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_reddit.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_reddit.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final DrawableResource m102567g0() {
        return new DrawableResource("drawable:ic_search_field", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_search_field.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final DrawableResource m102569h0() {
        return new DrawableResource("drawable:ic_small_next", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_small_next.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final DrawableResource m102571i0() {
        return new DrawableResource("drawable:ic_subscription", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_subscription.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_subscription.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final DrawableResource m102573j0() {
        return new DrawableResource("drawable:ic_telegram", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_telegram.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_telegram.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final DrawableResource m102575k0() {
        return new DrawableResource("drawable:ic_vertical_scroll", SetsKt.m151241d(new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_vertical_scroll.xml", -1L, -1L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final DrawableResource m102577l0() {
        return new DrawableResource("drawable:ic_x", SetsKt.m151246i(new ResourceItem(SetsKt.m151241d(ThemeQualifier.DARK), "composeResources/com.kursx.smartbook.drawables/drawable-dark/ic_x.xml", -1L, -1L), new ResourceItem(SetsKt.m151242e(), "composeResources/com.kursx.smartbook.drawables/drawable/ic_x.xml", -1L, -1L)));
    }

    /* JADX INFO: renamed from: w */
    public static final DrawableResource m102588w(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102524w();
    }

    /* JADX INFO: renamed from: x */
    public static final DrawableResource m102589x(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102525x();
    }

    /* JADX INFO: renamed from: y */
    public static final DrawableResource m102590y(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102526y();
    }

    /* JADX INFO: renamed from: z */
    public static final DrawableResource m102591z(Res.drawable drawableVar) {
        Intrinsics.m151744j(drawableVar, "<this>");
        return CommonMainDrawable0.f109030a.m102527z();
    }
}

package com.yandex.div.internal.core;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.expression.ExpressionResolverImpl;
import com.yandex.div.core.expression.variables.VariableSource;
import com.yandex.div.data.Variable;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivCollectionItemBuilder;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivCustom;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivGifImage;
import com.yandex.div2.DivGrid;
import com.yandex.div2.DivImage;
import com.yandex.div2.DivIndicator;
import com.yandex.div2.DivInput;
import com.yandex.div2.DivPager;
import com.yandex.div2.DivSelect;
import com.yandex.div2.DivSeparator;
import com.yandex.div2.DivSlider;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTabs;
import com.yandex.div2.DivText;
import com.yandex.div2.DivVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Settings;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u001a!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0019\u001a\u0004\u0018\u00010\u0004*\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001e\u001a\u0004\u0018\u00010\u0001*\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010\"\u001a\u00020\r*\u00020\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#\u001a!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020$2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b%\u0010&\u001a!\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020'2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020*2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b+\u0010,\u001a'\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b-\u0010.\u001a\u001b\u0010/\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b/\u00100\"\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b1\u00102\"\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u0003*\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106\"\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u0003*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b7\u00108\"\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u0003*\u00020$8F¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u0003*\u00020\n8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006="}, m150671d2 = {"Lcom/yandex/div2/DivContainer;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "c", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lcom/yandex/div2/DivGallery;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivGallery;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lcom/yandex/div2/DivPager;", "e", "(Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lcom/yandex/div2/Div;", "items", "Lcom/yandex/div2/DivCollectionItemBuilder;", "itemBuilder", "f", "(Ljava/util/List;Lcom/yandex/div2/DivCollectionItemBuilder;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "a", "(Lcom/yandex/div2/DivCollectionItemBuilder;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "", "data", "", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivCollectionItemBuilder;Ljava/lang/Object;ILcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/internal/core/DivItemBuilderResult;", "i", "(Lcom/yandex/div2/DivCollectionItemBuilder;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/json/expressions/ExpressionResolver;", "dataElement", "j", "(Lcom/yandex/div2/DivCollectionItemBuilder;Ljava/lang/Object;ILcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/json/expressions/ExpressionResolver;", "", "id", "g", "(Lcom/yandex/div2/Div;Ljava/lang/String;)Lcom/yandex/div2/Div;", "Lcom/yandex/div2/DivGrid;", TtmlNode.TAG_P, "(Lcom/yandex/div2/DivGrid;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lcom/yandex/div2/DivTabs;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div2/DivTabs;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lcom/yandex/div2/DivState;", "r", "(Lcom/yandex/div2/DivState;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "s", "(Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "t", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/internal/core/DivItemBuilderResult;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div2/DivContainer;)Ljava/util/List;", "nonNullItems", "Lcom/yandex/div2/DivCustom;", "l", "(Lcom/yandex/div2/DivCustom;)Ljava/util/List;", "m", "(Lcom/yandex/div2/DivGallery;)Ljava/util/List;", C13832nb.f102296q, "(Lcom/yandex/div2/DivGrid;)Ljava/util/List;", "o", "(Lcom/yandex/div2/DivPager;)Ljava/util/List;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivCollectionExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final List m123259a(DivCollectionItemBuilder divCollectionItemBuilder, ExpressionResolver resolver) throws JSONException {
        Intrinsics.m151744j(divCollectionItemBuilder, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        JSONArray jSONArray = (JSONArray) divCollectionItemBuilder.data.mo124184c(resolver);
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = jSONArray.get(i3);
            Intrinsics.m151743i(obj, "get(i)");
            DivItemBuilderResult divItemBuilderResultM123260b = m123260b(divCollectionItemBuilder, obj, i3, resolver);
            if (divItemBuilderResultM123260b != null) {
                arrayList.add(divItemBuilderResultM123260b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static final DivItemBuilderResult m123260b(DivCollectionItemBuilder divCollectionItemBuilder, Object obj, int i3, ExpressionResolver expressionResolver) {
        Object next;
        ExpressionResolver expressionResolverM123268j = m123268j(divCollectionItemBuilder, obj, i3, expressionResolver);
        if (expressionResolverM123268j == null) {
            return null;
        }
        Iterator it = divCollectionItemBuilder.prototypes.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Boolean) ((DivCollectionItemBuilder.Prototype) next).selector.mo124184c(expressionResolverM123268j)).booleanValue());
        DivCollectionItemBuilder.Prototype prototype = (DivCollectionItemBuilder.Prototype) next;
        if (prototype == null) {
            return null;
        }
        Div div = prototype.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
        Expression expression = prototype.id;
        return m123278t(m123265g(div, expression != null ? (String) expression.mo124184c(expressionResolverM123268j) : null), expressionResolverM123268j);
    }

    /* JADX INFO: renamed from: c */
    public static final List m123261c(DivContainer divContainer, ExpressionResolver resolver) {
        Intrinsics.m151744j(divContainer, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return m123264f(divContainer.items, divContainer.itemBuilder, resolver);
    }

    /* JADX INFO: renamed from: d */
    public static final List m123262d(DivGallery divGallery, ExpressionResolver resolver) {
        Intrinsics.m151744j(divGallery, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return m123264f(divGallery.items, divGallery.itemBuilder, resolver);
    }

    /* JADX INFO: renamed from: e */
    public static final List m123263e(DivPager divPager, ExpressionResolver resolver) {
        Intrinsics.m151744j(divPager, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return m123264f(divPager.items, divPager.itemBuilder, resolver);
    }

    /* JADX INFO: renamed from: f */
    private static final List m123264f(List list, DivCollectionItemBuilder divCollectionItemBuilder, ExpressionResolver expressionResolver) {
        List listM123277s;
        if (list == null || (listM123277s = m123277s(list, expressionResolver)) == null) {
            return divCollectionItemBuilder != null ? m123259a(divCollectionItemBuilder, expressionResolver) : CollectionsKt.m151042n();
        }
        return listM123277s;
    }

    /* JADX INFO: renamed from: g */
    private static final Div m123265g(Div div, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        if (div instanceof Div.Image) {
            return new Div.Image(DivImage.m126418h0(((Div.Image) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2097153, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null));
        }
        if (div instanceof Div.GifImage) {
            return new Div.GifImage(DivGifImage.m126139e0(((Div.GifImage) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -524289, 2047, null));
        }
        if (div instanceof Div.Text) {
            return new Div.Text(DivText.m128863B0(((Div.Text) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -16777217, 134217727, null));
        }
        if (div instanceof Div.Separator) {
            return new Div.Separator(DivSeparator.m127926W(((Div.Separator) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65537, 15, null));
        }
        if (div instanceof Div.Container) {
            Div.Container container = (Div.Container) div;
            DivContainer divContainerM124535e = container.getValue();
            List list = container.getValue().items;
            if (list != null) {
                List list2 = list;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList5.add(m123266h((Div) it.next(), null, 1, null));
                }
                arrayList4 = arrayList5;
            } else {
                arrayList4 = null;
            }
            return new Div.Container(DivContainer.m125147f0(divContainerM124535e, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, arrayList4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2621441, 8191, null));
        }
        if (div instanceof Div.Grid) {
            Div.Grid grid = (Div.Grid) div;
            DivGrid divGridM124539e = grid.getValue();
            List list3 = grid.getValue().items;
            if (list3 != null) {
                List list4 = list3;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.m151055y(list4, 10));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(m123266h((Div) it2.next(), null, 1, null));
                }
                arrayList3 = arrayList6;
            } else {
                arrayList3 = null;
            }
            return new Div.Grid(DivGrid.m126280d0(divGridM124539e, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, arrayList3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -786433, 127, null));
        }
        if (div instanceof Div.Gallery) {
            Div.Gallery gallery = (Div.Gallery) div;
            DivGallery divGalleryM124537e = gallery.getValue();
            List list5 = gallery.getValue().items;
            if (list5 != null) {
                List list6 = list5;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.m151055y(list6, 10));
                Iterator it3 = list6.iterator();
                while (it3.hasNext()) {
                    arrayList7.add(m123266h((Div) it3.next(), null, 1, null));
                }
                arrayList2 = arrayList7;
            } else {
                arrayList2 = null;
            }
            return new Div.Gallery(DivGallery.m125949s0(divGalleryM124537e, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, arrayList2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -294913, 511, null));
        }
        if (div instanceof Div.Pager) {
            Div.Pager pager = (Div.Pager) div;
            DivPager divPagerM124543e = pager.getValue();
            List list7 = pager.getValue().items;
            if (list7 != null) {
                List list8 = list7;
                ArrayList arrayList8 = new ArrayList(CollectionsKt.m151055y(list8, 10));
                Iterator it4 = list8.iterator();
                while (it4.hasNext()) {
                    arrayList8.add(m123266h((Div) it4.next(), null, 1, null));
                }
                arrayList = arrayList8;
            } else {
                arrayList = null;
            }
            return new Div.Pager(DivPager.m127304e0(divPagerM124543e, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, arrayList, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -69633, 127, null));
        }
        if (div instanceof Div.Tabs) {
            Div.Tabs tabs = (Div.Tabs) div;
            DivTabs divTabsM124548e = tabs.getValue();
            List<DivTabs.Item> list9 = tabs.getValue().items;
            ArrayList arrayList9 = new ArrayList(CollectionsKt.m151055y(list9, 10));
            for (DivTabs.Item item : list9) {
                arrayList9.add(DivTabs.Item.m128587d(item, m123266h(item.div, null, 1, null), null, null, 6, null));
            }
            return new Div.Tabs(DivTabs.m128577j0(divTabsM124548e, null, null, null, null, null, null, null, null, null, null, null, null, null, str, arrayList9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -24577, 511, null));
        }
        if (div instanceof Div.State) {
            Div.State state = (Div.State) div;
            DivState divStateM124547e = state.getValue();
            List<DivState.State> list10 = state.getValue().states;
            ArrayList arrayList10 = new ArrayList(CollectionsKt.m151055y(list10, 10));
            for (DivState.State state2 : list10) {
                Div div2 = state2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
                arrayList10.add(DivState.State.m128396d(state2, null, null, div2 != null ? m123266h(div2, null, 1, null) : null, null, null, 27, null));
            }
            return new Div.State(DivState.m128385a0(divStateM124547e, null, null, null, null, null, null, null, null, null, str, null, null, null, str, null, null, null, null, null, null, null, arrayList10, null, null, null, null, null, null, null, null, null, null, null, null, null, -2105857, 7, null));
        }
        if (div instanceof Div.Custom) {
            return new Div.Custom(DivCustom.m125398V(((Div.Custom) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8193, 1, null));
        }
        if (div instanceof Div.Indicator) {
            return new Div.Indicator(DivIndicator.m126631j0(((Div.Indicator) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -32769, 1023, null));
        }
        if (div instanceof Div.Slider) {
            return new Div.Slider(DivSlider.m128198X(((Div.Slider) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2049, 4095, null));
        }
        if (div instanceof Div.Input) {
            return new Div.Input(DivInput.m126772A0(((Div.Input) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -524289, 1048575, null));
        }
        if (div instanceof Div.Select) {
            return new Div.Select(DivSelect.m127768p0(((Div.Select) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -262145, 1023, null));
        }
        if (div instanceof Div.Video) {
            return new Div.Video(DivVideo.m129520e0(((Div.Video) div).getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -131073, 8191, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ Div m123266h(Div div, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = div.m124531d().getId();
        }
        return m123265g(div, str);
    }

    /* JADX INFO: renamed from: i */
    public static final ExpressionResolver m123267i(DivCollectionItemBuilder divCollectionItemBuilder, ExpressionResolver resolver) {
        ExpressionResolver expressionResolverM123268j;
        Intrinsics.m151744j(divCollectionItemBuilder, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        JSONArray jSONArray = (JSONArray) divCollectionItemBuilder.data.mo124184c(resolver);
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = jSONArray.get(i3);
            if ((obj instanceof Object) && (expressionResolverM123268j = m123268j(divCollectionItemBuilder, obj, i3, resolver)) != null) {
                return expressionResolverM123268j;
            }
        }
        return resolver;
    }

    /* JADX INFO: renamed from: j */
    private static final ExpressionResolver m123268j(DivCollectionItemBuilder divCollectionItemBuilder, Object obj, int i3, ExpressionResolver expressionResolver) {
        ExpressionResolverImpl expressionResolverImpl = expressionResolver instanceof ExpressionResolverImpl ? (ExpressionResolverImpl) expressionResolver : null;
        if (expressionResolverImpl == null) {
            return expressionResolver;
        }
        JSONObject jSONObjectM120372q = expressionResolverImpl.m120372q(obj, i3);
        if (jSONObjectM120372q == null) {
            return null;
        }
        VariableSource.Companion companion = VariableSource.INSTANCE;
        String str = divCollectionItemBuilder.dataElementName;
        return expressionResolverImpl.m120370i(companion.m120503a(MapsKt.m151210o(TuplesKt.m150704a(str, new Variable.DictVariable(str, jSONObjectM120372q)), TuplesKt.m150704a("index", new Variable.IntegerVariable("index", i3))), new Function1<String, Unit>() { // from class: com.yandex.div.internal.core.DivCollectionExtensionsKt$getItemResolver$localVariableSource$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((String) obj2);
                return Unit.f175455a;
            }

            public final void invoke(String it) {
                Intrinsics.m151744j(it, "it");
            }
        }, new ArrayList()));
    }

    /* JADX INFO: renamed from: k */
    public static final List m123269k(DivContainer divContainer) {
        Intrinsics.m151744j(divContainer, "<this>");
        List list = divContainer.items;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: l */
    public static final List m123270l(DivCustom divCustom) {
        Intrinsics.m151744j(divCustom, "<this>");
        List list = divCustom.items;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: m */
    public static final List m123271m(DivGallery divGallery) {
        Intrinsics.m151744j(divGallery, "<this>");
        List list = divGallery.items;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: n */
    public static final List m123272n(DivGrid divGrid) {
        Intrinsics.m151744j(divGrid, "<this>");
        List list = divGrid.items;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: o */
    public static final List m123273o(DivPager divPager) {
        Intrinsics.m151744j(divPager, "<this>");
        List list = divPager.items;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: p */
    public static final List m123274p(DivGrid divGrid, ExpressionResolver resolver) {
        Intrinsics.m151744j(divGrid, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return m123277s(m123272n(divGrid), resolver);
    }

    /* JADX INFO: renamed from: q */
    public static final List m123275q(DivTabs divTabs, ExpressionResolver resolver) {
        Intrinsics.m151744j(divTabs, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        List list = divTabs.items;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m123278t(((DivTabs.Item) it.next()).div, resolver));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static final List m123276r(DivState divState, ExpressionResolver resolver) {
        Intrinsics.m151744j(divState, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        List list = divState.states;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Div div = ((DivState.State) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
            DivItemBuilderResult divItemBuilderResultM123278t = div != null ? m123278t(div, resolver) : null;
            if (divItemBuilderResultM123278t != null) {
                arrayList.add(divItemBuilderResultM123278t);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public static final List m123277s(List list, ExpressionResolver resolver) {
        Intrinsics.m151744j(list, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m123278t((Div) it.next(), resolver));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static final DivItemBuilderResult m123278t(Div div, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return new DivItemBuilderResult(div, resolver);
    }
}

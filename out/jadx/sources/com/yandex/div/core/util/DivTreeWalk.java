package com.yandex.div.core.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractIterator;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0015\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\"#$%BO\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB\u0019\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, m150671d2 = {"Lcom/yandex/div/core/util/DivTreeWalk;", "Lkotlin/sequences/Sequence;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "Lcom/yandex/div2/Div;", "root", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lkotlin/Function1;", "", "onEnter", "", "onLeave", "", "maxDepth", "<init>", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;I)V", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", "iterator", "()Ljava/util/Iterator;", "predicate", "f", "(Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/util/DivTreeWalk;", "function", "g", "a", "Lcom/yandex/div2/Div;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "c", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "I", "BranchNode", "DivTreeWalkIterator", "LeafNode", "Node", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivTreeWalk implements Sequence<DivItemBuilderResult> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div root;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExpressionResolver resolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 onEnter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 onLeave;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int maxDepth;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/core/util/DivTreeWalk$BranchNode;", "Lcom/yandex/div/core/util/DivTreeWalk$Node;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "item", "Lkotlin/Function1;", "Lcom/yandex/div2/Div;", "", "onEnter", "", "onLeave", "<init>", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "()Lcom/yandex/div/internal/core/DivItemBuilderResult;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "getItem", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "rootVisited", "", "e", "Ljava/util/List;", "children", "", "f", "I", "childIndex", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class BranchNode implements Node {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final DivItemBuilderResult item;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function1 onEnter;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function1 onLeave;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean rootVisited;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private List children;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int childIndex;

        public BranchNode(DivItemBuilderResult item, Function1 function1, Function1 function2) {
            Intrinsics.m151744j(item, "item");
            this.item = item;
            this.onEnter = function1;
            this.onLeave = function2;
        }

        @Override // com.yandex.div.core.util.DivTreeWalk.Node
        /* JADX INFO: renamed from: a */
        public DivItemBuilderResult mo120760a() {
            if (!this.rootVisited) {
                Function1 function1 = this.onEnter;
                if (function1 != null && !((Boolean) function1.invoke(getItem().m123281c())).booleanValue()) {
                    return null;
                }
                this.rootVisited = true;
                return getItem();
            }
            List listM120765b = this.children;
            if (listM120765b == null) {
                listM120765b = DivTreeWalkKt.m120765b(getItem().m123281c(), getItem().m123282d());
                this.children = listM120765b;
            }
            if (this.childIndex < listM120765b.size()) {
                int i3 = this.childIndex;
                this.childIndex = i3 + 1;
                return (DivItemBuilderResult) listM120765b.get(i3);
            }
            Function1 function2 = this.onLeave;
            if (function2 == null) {
                return null;
            }
            function2.invoke(getItem().m123281c());
            return null;
        }

        @Override // com.yandex.div.core.util.DivTreeWalk.Node
        public DivItemBuilderResult getItem() {
            return this.item;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/core/util/DivTreeWalk$DivTreeWalkIterator;", "Lkotlin/collections/AbstractIterator;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "Lcom/yandex/div2/Div;", "root", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "<init>", "(Lcom/yandex/div/core/util/DivTreeWalk;Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "g", "()Lcom/yandex/div/internal/core/DivItemBuilderResult;", "item", "Lcom/yandex/div/core/util/DivTreeWalk$Node;", "h", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;)Lcom/yandex/div/core/util/DivTreeWalk$Node;", "", "a", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/Div;", "f", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "stack", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private final class DivTreeWalkIterator extends AbstractIterator<DivItemBuilderResult> {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Div root;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final ExpressionResolver resolver;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final ArrayDeque stack;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ DivTreeWalk f132396h;

        public DivTreeWalkIterator(DivTreeWalk divTreeWalk, Div root, ExpressionResolver resolver) {
            Intrinsics.m151744j(root, "root");
            Intrinsics.m151744j(resolver, "resolver");
            this.f132396h = divTreeWalk;
            this.root = root;
            this.resolver = resolver;
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.addLast(m120762h(DivCollectionExtensionsKt.m123278t(root, resolver)));
            this.stack = arrayDeque;
        }

        /* JADX INFO: renamed from: g */
        private final DivItemBuilderResult m120761g() {
            Node node = (Node) this.stack.m150838o();
            if (node == null) {
                return null;
            }
            DivItemBuilderResult divItemBuilderResultMo120760a = node.mo120760a();
            if (divItemBuilderResultMo120760a == null) {
                this.stack.removeLast();
                return m120761g();
            }
            if (divItemBuilderResultMo120760a == node.getItem() || DivUtilKt.m120774h(divItemBuilderResultMo120760a.m123281c()) || this.stack.size() >= this.f132396h.maxDepth) {
                return divItemBuilderResultMo120760a;
            }
            this.stack.addLast(m120762h(divItemBuilderResultMo120760a));
            return m120761g();
        }

        /* JADX INFO: renamed from: h */
        private final Node m120762h(DivItemBuilderResult item) {
            return DivUtilKt.m120773g(item.m123281c()) ? new BranchNode(item, this.f132396h.onEnter, this.f132396h.onLeave) : new LeafNode(item);
        }

        @Override // kotlin.collections.AbstractIterator
        /* JADX INFO: renamed from: a */
        protected void mo120763a() {
            DivItemBuilderResult divItemBuilderResultM120761g = m120761g();
            if (divItemBuilderResultM120761g != null) {
                m150807d(divItemBuilderResultM120761g);
            } else {
                m150806b();
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/core/util/DivTreeWalk$LeafNode;", "Lcom/yandex/div/core/util/DivTreeWalk$Node;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "item", "<init>", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;)V", "a", "()Lcom/yandex/div/internal/core/DivItemBuilderResult;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "getItem", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "visited", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class LeafNode implements Node {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final DivItemBuilderResult item;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean visited;

        public LeafNode(DivItemBuilderResult item) {
            Intrinsics.m151744j(item, "item");
            this.item = item;
        }

        @Override // com.yandex.div.core.util.DivTreeWalk.Node
        /* JADX INFO: renamed from: a */
        public DivItemBuilderResult mo120760a() {
            if (this.visited) {
                return null;
            }
            this.visited = true;
            return getItem();
        }

        @Override // com.yandex.div.core.util.DivTreeWalk.Node
        public DivItemBuilderResult getItem() {
            return this.item;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bb\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/util/DivTreeWalk$Node;", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "a", "()Lcom/yandex/div/internal/core/DivItemBuilderResult;", "getItem", "item", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private interface Node {
        /* JADX INFO: renamed from: a */
        DivItemBuilderResult mo120760a();

        DivItemBuilderResult getItem();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DivTreeWalk(Div root, ExpressionResolver resolver) {
        this(root, resolver, null, null, 0, 16, null);
        Intrinsics.m151744j(root, "root");
        Intrinsics.m151744j(resolver, "resolver");
    }

    private DivTreeWalk(Div div, ExpressionResolver expressionResolver, Function1 function1, Function1 function2, int i3) {
        this.root = div;
        this.resolver = expressionResolver;
        this.onEnter = function1;
        this.onLeave = function2;
        this.maxDepth = i3;
    }

    /* synthetic */ DivTreeWalk(Div div, ExpressionResolver expressionResolver, Function1 function1, Function1 function2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(div, expressionResolver, function1, function2, (i4 & 16) != 0 ? Integer.MAX_VALUE : i3);
    }

    /* JADX INFO: renamed from: f */
    public final DivTreeWalk m120758f(Function1 predicate) {
        Intrinsics.m151744j(predicate, "predicate");
        return new DivTreeWalk(this.root, this.resolver, predicate, this.onLeave, this.maxDepth);
    }

    /* JADX INFO: renamed from: g */
    public final DivTreeWalk m120759g(Function1 function) {
        Intrinsics.m151744j(function, "function");
        return new DivTreeWalk(this.root, this.resolver, this.onEnter, function, this.maxDepth);
    }

    @Override // kotlin.sequences.Sequence
    /* JADX INFO: renamed from: iterator */
    public Iterator getF180295a() {
        return new DivTreeWalkIterator(this, this.root, this.resolver);
    }
}

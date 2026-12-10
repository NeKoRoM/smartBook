package ru.yoomoney.sdk.march;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/march/Source;", "A", "", "Cancel", "Run", "Lru/yoomoney/sdk/march/Source$Cancel;", "Lru/yoomoney/sdk/march/Source$Run;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class Source<A> {

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/march/Source$Cancel;", "A", "Lru/yoomoney/sdk/march/Source;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Cancel<A> extends Source<A> {
    }

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/march/Source$Run;", "A", "Lru/yoomoney/sdk/march/Source;", "Flow", "Func", "Lru/yoomoney/sdk/march/Source$Run$Flow;", "Lru/yoomoney/sdk/march/Source$Run$Func;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Run<A> extends Source<A> {

        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/march/Source$Run$Flow;", "A", "Lru/yoomoney/sdk/march/Source$Run;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Flow<A> extends Run<A> {
        }

        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/march/Source$Run$Func;", "A", "Lru/yoomoney/sdk/march/Source$Run;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Func<A> extends Run<A> {
        }
    }
}

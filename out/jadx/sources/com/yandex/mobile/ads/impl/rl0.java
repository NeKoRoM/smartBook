package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class rl0 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m140388a(long j3) {
        if (j3 < 0) {
            return "invalid";
        }
        if (j3 < 1000) {
            return "<1";
        }
        if (1000 <= j3 && j3 < 2001) {
            return "1-2";
        }
        if (2001 <= j3 && j3 < 3001) {
            return "2-3";
        }
        if (3001 <= j3 && j3 < 5001) {
            return "3-5";
        }
        if (5001 <= j3 && j3 < 10001) {
            return "5-10";
        }
        if (10001 <= j3 && j3 < 15001) {
            return "10-15";
        }
        if (15001 <= j3 && j3 < 20001) {
            return "15-20";
        }
        if (20001 <= j3 && j3 < 30001) {
            return "20-30";
        }
        if (30001 <= j3 && j3 < 60001) {
            return "30-60";
        }
        if (60001 <= j3 && j3 < 300001) {
            return "60-300";
        }
        if (300001 > j3 || j3 >= 1800001) {
            return (1800001 > j3 || j3 >= 7200001) ? ">7200" : "1800-7200";
        }
        return "300-1800";
    }
}

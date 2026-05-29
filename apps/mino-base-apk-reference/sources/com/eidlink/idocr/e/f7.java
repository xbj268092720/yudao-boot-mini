package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: RIPEMD160Digest.java */
/* loaded from: classes.dex */
public class f7 extends a7 {
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int[] i;
    public int j;

    public f7() {
        this.i = new int[16];
        a();
    }

    public final int a(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    public final int a(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    public final void a(f7 f7Var) {
        super.a((a7) f7Var);
        this.d = f7Var.d;
        this.e = f7Var.e;
        this.f = f7Var.f;
        this.g = f7Var.g;
        this.h = f7Var.h;
        int[] iArr = f7Var.i;
        System.arraycopy(iArr, 0, this.i, 0, iArr.length);
        this.j = f7Var.j;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 20;
    }

    public final int b(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    public final int c(int i, int i2, int i3) {
        return (i | (~i2)) ^ i3;
    }

    public final int d(int i, int i2, int i3) {
        return (i & i3) | (i2 & (~i3));
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new f7(this);
    }

    @Override // com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        e();
        a(this.d, bArr, i);
        a(this.e, bArr, i + 4);
        a(this.f, bArr, i + 8);
        a(this.g, bArr, i + 12);
        a(this.h, bArr, i + 16);
        a();
        return 20;
    }

    public final int e(int i, int i2, int i3) {
        return i ^ (i2 | (~i3));
    }

    @Override // com.eidlink.idocr.e.a7
    public void f() {
        int i = this.d;
        int i2 = this.e;
        int i3 = this.f;
        int i4 = this.g;
        int i5 = this.h;
        int iA = a(a(i2, i3, i4) + i + this.i[0], 11) + i5;
        int iA2 = a(i3, 10);
        int iA3 = a(a(iA, i2, iA2) + i5 + this.i[1], 14) + i4;
        int iA4 = a(i2, 10);
        int iA5 = a(a(iA3, iA, iA4) + i4 + this.i[2], 15) + iA2;
        int iA6 = a(iA, 10);
        int iA7 = a(iA2 + a(iA5, iA3, iA6) + this.i[3], 12) + iA4;
        int iA8 = a(iA3, 10);
        int iA9 = a(iA4 + a(iA7, iA5, iA8) + this.i[4], 5) + iA6;
        int iA10 = a(iA5, 10);
        int iA11 = a(iA6 + a(iA9, iA7, iA10) + this.i[5], 8) + iA8;
        int iA12 = a(iA7, 10);
        int iA13 = a(iA8 + a(iA11, iA9, iA12) + this.i[6], 7) + iA10;
        int iA14 = a(iA9, 10);
        int iA15 = a(iA10 + a(iA13, iA11, iA14) + this.i[7], 9) + iA12;
        int iA16 = a(iA11, 10);
        int iA17 = a(iA12 + a(iA15, iA13, iA16) + this.i[8], 11) + iA14;
        int iA18 = a(iA13, 10);
        int iA19 = a(iA14 + a(iA17, iA15, iA18) + this.i[9], 13) + iA16;
        int iA20 = a(iA15, 10);
        int iA21 = a(iA16 + a(iA19, iA17, iA20) + this.i[10], 14) + iA18;
        int iA22 = a(iA17, 10);
        int iA23 = a(iA18 + a(iA21, iA19, iA22) + this.i[11], 15) + iA20;
        int iA24 = a(iA19, 10);
        int iA25 = a(iA20 + a(iA23, iA21, iA24) + this.i[12], 6) + iA22;
        int iA26 = a(iA21, 10);
        int iA27 = a(iA22 + a(iA25, iA23, iA26) + this.i[13], 7) + iA24;
        int iA28 = a(iA23, 10);
        int iA29 = a(iA24 + a(iA27, iA25, iA28) + this.i[14], 9) + iA26;
        int iA30 = a(iA25, 10);
        int iA31 = a(iA26 + a(iA29, iA27, iA30) + this.i[15], 8) + iA28;
        int iA32 = a(iA27, 10);
        int iA33 = a(i + e(i2, i3, i4) + this.i[5] + 1352829926, 8) + i5;
        int iA34 = a(i3, 10);
        int iA35 = a(i5 + e(iA33, i2, iA34) + this.i[14] + 1352829926, 9) + i4;
        int iA36 = a(i2, 10);
        int iA37 = a(i4 + e(iA35, iA33, iA36) + this.i[7] + 1352829926, 9) + iA34;
        int iA38 = a(iA33, 10);
        int iA39 = a(iA34 + e(iA37, iA35, iA38) + this.i[0] + 1352829926, 11) + iA36;
        int iA40 = a(iA35, 10);
        int iA41 = a(iA36 + e(iA39, iA37, iA40) + this.i[9] + 1352829926, 13) + iA38;
        int iA42 = a(iA37, 10);
        int iA43 = a(iA38 + e(iA41, iA39, iA42) + this.i[2] + 1352829926, 15) + iA40;
        int iA44 = a(iA39, 10);
        int iA45 = a(iA40 + e(iA43, iA41, iA44) + this.i[11] + 1352829926, 15) + iA42;
        int iA46 = a(iA41, 10);
        int iA47 = a(iA42 + e(iA45, iA43, iA46) + this.i[4] + 1352829926, 5) + iA44;
        int iA48 = a(iA43, 10);
        int iA49 = a(iA44 + e(iA47, iA45, iA48) + this.i[13] + 1352829926, 7) + iA46;
        int iA50 = a(iA45, 10);
        int iA51 = a(iA46 + e(iA49, iA47, iA50) + this.i[6] + 1352829926, 7) + iA48;
        int iA52 = a(iA47, 10);
        int iA53 = a(iA48 + e(iA51, iA49, iA52) + this.i[15] + 1352829926, 8) + iA50;
        int iA54 = a(iA49, 10);
        int iA55 = a(iA50 + e(iA53, iA51, iA54) + this.i[8] + 1352829926, 11) + iA52;
        int iA56 = a(iA51, 10);
        int iA57 = a(iA52 + e(iA55, iA53, iA56) + this.i[1] + 1352829926, 14) + iA54;
        int iA58 = a(iA53, 10);
        int iA59 = a(iA54 + e(iA57, iA55, iA58) + this.i[10] + 1352829926, 14) + iA56;
        int iA60 = a(iA55, 10);
        int iA61 = a(iA56 + e(iA59, iA57, iA60) + this.i[3] + 1352829926, 12) + iA58;
        int iA62 = a(iA57, 10);
        int iA63 = a(iA58 + e(iA61, iA59, iA62) + this.i[12] + 1352829926, 6) + iA60;
        int iA64 = a(iA59, 10);
        int iA65 = a(iA28 + b(iA31, iA29, iA32) + this.i[7] + 1518500249, 7) + iA30;
        int iA66 = a(iA29, 10);
        int iA67 = a(iA30 + b(iA65, iA31, iA66) + this.i[4] + 1518500249, 6) + iA32;
        int iA68 = a(iA31, 10);
        int iA69 = a(iA32 + b(iA67, iA65, iA68) + this.i[13] + 1518500249, 8) + iA66;
        int iA70 = a(iA65, 10);
        int iA71 = a(iA66 + b(iA69, iA67, iA70) + this.i[1] + 1518500249, 13) + iA68;
        int iA72 = a(iA67, 10);
        int iA73 = a(iA68 + b(iA71, iA69, iA72) + this.i[10] + 1518500249, 11) + iA70;
        int iA74 = a(iA69, 10);
        int iA75 = a(iA70 + b(iA73, iA71, iA74) + this.i[6] + 1518500249, 9) + iA72;
        int iA76 = a(iA71, 10);
        int iA77 = a(iA72 + b(iA75, iA73, iA76) + this.i[15] + 1518500249, 7) + iA74;
        int iA78 = a(iA73, 10);
        int iA79 = a(iA74 + b(iA77, iA75, iA78) + this.i[3] + 1518500249, 15) + iA76;
        int iA80 = a(iA75, 10);
        int iA81 = a(iA76 + b(iA79, iA77, iA80) + this.i[12] + 1518500249, 7) + iA78;
        int iA82 = a(iA77, 10);
        int iA83 = a(iA78 + b(iA81, iA79, iA82) + this.i[0] + 1518500249, 12) + iA80;
        int iA84 = a(iA79, 10);
        int iA85 = a(iA80 + b(iA83, iA81, iA84) + this.i[9] + 1518500249, 15) + iA82;
        int iA86 = a(iA81, 10);
        int iA87 = a(iA82 + b(iA85, iA83, iA86) + this.i[5] + 1518500249, 9) + iA84;
        int iA88 = a(iA83, 10);
        int iA89 = a(iA84 + b(iA87, iA85, iA88) + this.i[2] + 1518500249, 11) + iA86;
        int iA90 = a(iA85, 10);
        int iA91 = a(iA86 + b(iA89, iA87, iA90) + this.i[14] + 1518500249, 7) + iA88;
        int iA92 = a(iA87, 10);
        int iA93 = a(iA88 + b(iA91, iA89, iA92) + this.i[11] + 1518500249, 13) + iA90;
        int iA94 = a(iA89, 10);
        int iA95 = a(iA90 + b(iA93, iA91, iA94) + this.i[8] + 1518500249, 12) + iA92;
        int iA96 = a(iA91, 10);
        int iA97 = a(iA60 + d(iA63, iA61, iA64) + this.i[6] + 1548603684, 9) + iA62;
        int iA98 = a(iA61, 10);
        int iA99 = a(iA62 + d(iA97, iA63, iA98) + this.i[11] + 1548603684, 13) + iA64;
        int iA100 = a(iA63, 10);
        int iA101 = a(iA64 + d(iA99, iA97, iA100) + this.i[3] + 1548603684, 15) + iA98;
        int iA102 = a(iA97, 10);
        int iA103 = a(iA98 + d(iA101, iA99, iA102) + this.i[7] + 1548603684, 7) + iA100;
        int iA104 = a(iA99, 10);
        int iA105 = a(iA100 + d(iA103, iA101, iA104) + this.i[0] + 1548603684, 12) + iA102;
        int iA106 = a(iA101, 10);
        int iA107 = a(iA102 + d(iA105, iA103, iA106) + this.i[13] + 1548603684, 8) + iA104;
        int iA108 = a(iA103, 10);
        int iA109 = a(iA104 + d(iA107, iA105, iA108) + this.i[5] + 1548603684, 9) + iA106;
        int iA110 = a(iA105, 10);
        int iA111 = a(iA106 + d(iA109, iA107, iA110) + this.i[10] + 1548603684, 11) + iA108;
        int iA112 = a(iA107, 10);
        int iA113 = a(iA108 + d(iA111, iA109, iA112) + this.i[14] + 1548603684, 7) + iA110;
        int iA114 = a(iA109, 10);
        int iA115 = a(iA110 + d(iA113, iA111, iA114) + this.i[15] + 1548603684, 7) + iA112;
        int iA116 = a(iA111, 10);
        int iA117 = a(iA112 + d(iA115, iA113, iA116) + this.i[8] + 1548603684, 12) + iA114;
        int iA118 = a(iA113, 10);
        int iA119 = a(iA114 + d(iA117, iA115, iA118) + this.i[12] + 1548603684, 7) + iA116;
        int iA120 = a(iA115, 10);
        int iA121 = a(iA116 + d(iA119, iA117, iA120) + this.i[4] + 1548603684, 6) + iA118;
        int iA122 = a(iA117, 10);
        int iA123 = a(iA118 + d(iA121, iA119, iA122) + this.i[9] + 1548603684, 15) + iA120;
        int iA124 = a(iA119, 10);
        int iA125 = a(iA120 + d(iA123, iA121, iA124) + this.i[1] + 1548603684, 13) + iA122;
        int iA126 = a(iA121, 10);
        int iA127 = a(iA122 + d(iA125, iA123, iA126) + this.i[2] + 1548603684, 11) + iA124;
        int iA128 = a(iA123, 10);
        int iA129 = a(iA92 + c(iA95, iA93, iA96) + this.i[3] + 1859775393, 11) + iA94;
        int iA130 = a(iA93, 10);
        int iA131 = a(iA94 + c(iA129, iA95, iA130) + this.i[10] + 1859775393, 13) + iA96;
        int iA132 = a(iA95, 10);
        int iA133 = a(iA96 + c(iA131, iA129, iA132) + this.i[14] + 1859775393, 6) + iA130;
        int iA134 = a(iA129, 10);
        int iA135 = a(iA130 + c(iA133, iA131, iA134) + this.i[4] + 1859775393, 7) + iA132;
        int iA136 = a(iA131, 10);
        int iA137 = a(iA132 + c(iA135, iA133, iA136) + this.i[9] + 1859775393, 14) + iA134;
        int iA138 = a(iA133, 10);
        int iA139 = a(iA134 + c(iA137, iA135, iA138) + this.i[15] + 1859775393, 9) + iA136;
        int iA140 = a(iA135, 10);
        int iA141 = a(iA136 + c(iA139, iA137, iA140) + this.i[8] + 1859775393, 13) + iA138;
        int iA142 = a(iA137, 10);
        int iA143 = a(iA138 + c(iA141, iA139, iA142) + this.i[1] + 1859775393, 15) + iA140;
        int iA144 = a(iA139, 10);
        int iA145 = a(iA140 + c(iA143, iA141, iA144) + this.i[2] + 1859775393, 14) + iA142;
        int iA146 = a(iA141, 10);
        int iA147 = a(iA142 + c(iA145, iA143, iA146) + this.i[7] + 1859775393, 8) + iA144;
        int iA148 = a(iA143, 10);
        int iA149 = a(iA144 + c(iA147, iA145, iA148) + this.i[0] + 1859775393, 13) + iA146;
        int iA150 = a(iA145, 10);
        int iA151 = a(iA146 + c(iA149, iA147, iA150) + this.i[6] + 1859775393, 6) + iA148;
        int iA152 = a(iA147, 10);
        int iA153 = a(iA148 + c(iA151, iA149, iA152) + this.i[13] + 1859775393, 5) + iA150;
        int iA154 = a(iA149, 10);
        int iA155 = a(iA150 + c(iA153, iA151, iA154) + this.i[11] + 1859775393, 12) + iA152;
        int iA156 = a(iA151, 10);
        int iA157 = a(iA152 + c(iA155, iA153, iA156) + this.i[5] + 1859775393, 7) + iA154;
        int iA158 = a(iA153, 10);
        int iA159 = a(iA154 + c(iA157, iA155, iA158) + this.i[12] + 1859775393, 5) + iA156;
        int iA160 = a(iA155, 10);
        int iA161 = a(iA124 + c(iA127, iA125, iA128) + this.i[15] + 1836072691, 9) + iA126;
        int iA162 = a(iA125, 10);
        int iA163 = a(iA126 + c(iA161, iA127, iA162) + this.i[5] + 1836072691, 7) + iA128;
        int iA164 = a(iA127, 10);
        int iA165 = a(iA128 + c(iA163, iA161, iA164) + this.i[1] + 1836072691, 15) + iA162;
        int iA166 = a(iA161, 10);
        int iA167 = a(iA162 + c(iA165, iA163, iA166) + this.i[3] + 1836072691, 11) + iA164;
        int iA168 = a(iA163, 10);
        int iA169 = a(iA164 + c(iA167, iA165, iA168) + this.i[7] + 1836072691, 8) + iA166;
        int iA170 = a(iA165, 10);
        int iA171 = a(iA166 + c(iA169, iA167, iA170) + this.i[14] + 1836072691, 6) + iA168;
        int iA172 = a(iA167, 10);
        int iA173 = a(iA168 + c(iA171, iA169, iA172) + this.i[6] + 1836072691, 6) + iA170;
        int iA174 = a(iA169, 10);
        int iA175 = a(iA170 + c(iA173, iA171, iA174) + this.i[9] + 1836072691, 14) + iA172;
        int iA176 = a(iA171, 10);
        int iA177 = a(iA172 + c(iA175, iA173, iA176) + this.i[11] + 1836072691, 12) + iA174;
        int iA178 = a(iA173, 10);
        int iA179 = a(iA174 + c(iA177, iA175, iA178) + this.i[8] + 1836072691, 13) + iA176;
        int iA180 = a(iA175, 10);
        int iA181 = a(iA176 + c(iA179, iA177, iA180) + this.i[12] + 1836072691, 5) + iA178;
        int iA182 = a(iA177, 10);
        int iA183 = a(iA178 + c(iA181, iA179, iA182) + this.i[2] + 1836072691, 14) + iA180;
        int iA184 = a(iA179, 10);
        int iA185 = a(iA180 + c(iA183, iA181, iA184) + this.i[10] + 1836072691, 13) + iA182;
        int iA186 = a(iA181, 10);
        int iA187 = a(iA182 + c(iA185, iA183, iA186) + this.i[0] + 1836072691, 13) + iA184;
        int iA188 = a(iA183, 10);
        int iA189 = a(iA184 + c(iA187, iA185, iA188) + this.i[4] + 1836072691, 7) + iA186;
        int iA190 = a(iA185, 10);
        int iA191 = a(iA186 + c(iA189, iA187, iA190) + this.i[13] + 1836072691, 5) + iA188;
        int iA192 = a(iA187, 10);
        int iA193 = a(((iA156 + d(iA159, iA157, iA160)) + this.i[1]) - 1894007588, 11) + iA158;
        int iA194 = a(iA157, 10);
        int iA195 = a(((iA158 + d(iA193, iA159, iA194)) + this.i[9]) - 1894007588, 12) + iA160;
        int iA196 = a(iA159, 10);
        int iA197 = a(((iA160 + d(iA195, iA193, iA196)) + this.i[11]) - 1894007588, 14) + iA194;
        int iA198 = a(iA193, 10);
        int iA199 = a(((iA194 + d(iA197, iA195, iA198)) + this.i[10]) - 1894007588, 15) + iA196;
        int iA200 = a(iA195, 10);
        int iA201 = a(((iA196 + d(iA199, iA197, iA200)) + this.i[0]) - 1894007588, 14) + iA198;
        int iA202 = a(iA197, 10);
        int iA203 = a(((iA198 + d(iA201, iA199, iA202)) + this.i[8]) - 1894007588, 15) + iA200;
        int iA204 = a(iA199, 10);
        int iA205 = a(((iA200 + d(iA203, iA201, iA204)) + this.i[12]) - 1894007588, 9) + iA202;
        int iA206 = a(iA201, 10);
        int iA207 = a(((iA202 + d(iA205, iA203, iA206)) + this.i[4]) - 1894007588, 8) + iA204;
        int iA208 = a(iA203, 10);
        int iA209 = a(((iA204 + d(iA207, iA205, iA208)) + this.i[13]) - 1894007588, 9) + iA206;
        int iA210 = a(iA205, 10);
        int iA211 = a(((iA206 + d(iA209, iA207, iA210)) + this.i[3]) - 1894007588, 14) + iA208;
        int iA212 = a(iA207, 10);
        int iA213 = a(((iA208 + d(iA211, iA209, iA212)) + this.i[7]) - 1894007588, 5) + iA210;
        int iA214 = a(iA209, 10);
        int iA215 = a(((iA210 + d(iA213, iA211, iA214)) + this.i[15]) - 1894007588, 6) + iA212;
        int iA216 = a(iA211, 10);
        int iA217 = a(((iA212 + d(iA215, iA213, iA216)) + this.i[14]) - 1894007588, 8) + iA214;
        int iA218 = a(iA213, 10);
        int iA219 = a(((iA214 + d(iA217, iA215, iA218)) + this.i[5]) - 1894007588, 6) + iA216;
        int iA220 = a(iA215, 10);
        int iA221 = a(((iA216 + d(iA219, iA217, iA220)) + this.i[6]) - 1894007588, 5) + iA218;
        int iA222 = a(iA217, 10);
        int iA223 = a(((iA218 + d(iA221, iA219, iA222)) + this.i[2]) - 1894007588, 12) + iA220;
        int iA224 = a(iA219, 10);
        int iA225 = a(iA188 + b(iA191, iA189, iA192) + this.i[8] + 2053994217, 15) + iA190;
        int iA226 = a(iA189, 10);
        int iA227 = a(iA190 + b(iA225, iA191, iA226) + this.i[6] + 2053994217, 5) + iA192;
        int iA228 = a(iA191, 10);
        int iA229 = a(iA192 + b(iA227, iA225, iA228) + this.i[4] + 2053994217, 8) + iA226;
        int iA230 = a(iA225, 10);
        int iA231 = a(iA226 + b(iA229, iA227, iA230) + this.i[1] + 2053994217, 11) + iA228;
        int iA232 = a(iA227, 10);
        int iA233 = a(iA228 + b(iA231, iA229, iA232) + this.i[3] + 2053994217, 14) + iA230;
        int iA234 = a(iA229, 10);
        int iA235 = a(iA230 + b(iA233, iA231, iA234) + this.i[11] + 2053994217, 14) + iA232;
        int iA236 = a(iA231, 10);
        int iA237 = a(iA232 + b(iA235, iA233, iA236) + this.i[15] + 2053994217, 6) + iA234;
        int iA238 = a(iA233, 10);
        int iA239 = a(iA234 + b(iA237, iA235, iA238) + this.i[0] + 2053994217, 14) + iA236;
        int iA240 = a(iA235, 10);
        int iA241 = a(iA236 + b(iA239, iA237, iA240) + this.i[5] + 2053994217, 6) + iA238;
        int iA242 = a(iA237, 10);
        int iA243 = a(iA238 + b(iA241, iA239, iA242) + this.i[12] + 2053994217, 9) + iA240;
        int iA244 = a(iA239, 10);
        int iA245 = a(iA240 + b(iA243, iA241, iA244) + this.i[2] + 2053994217, 12) + iA242;
        int iA246 = a(iA241, 10);
        int iA247 = a(iA242 + b(iA245, iA243, iA246) + this.i[13] + 2053994217, 9) + iA244;
        int iA248 = a(iA243, 10);
        int iA249 = a(iA244 + b(iA247, iA245, iA248) + this.i[9] + 2053994217, 12) + iA246;
        int iA250 = a(iA245, 10);
        int iA251 = a(iA246 + b(iA249, iA247, iA250) + this.i[7] + 2053994217, 5) + iA248;
        int iA252 = a(iA247, 10);
        int iA253 = a(iA248 + b(iA251, iA249, iA252) + this.i[10] + 2053994217, 15) + iA250;
        int iA254 = a(iA249, 10);
        int iA255 = a(iA250 + b(iA253, iA251, iA254) + this.i[14] + 2053994217, 8) + iA252;
        int iA256 = a(iA251, 10);
        int iA257 = a(((iA220 + e(iA223, iA221, iA224)) + this.i[4]) - 1454113458, 9) + iA222;
        int iA258 = a(iA221, 10);
        int iA259 = a(((iA222 + e(iA257, iA223, iA258)) + this.i[0]) - 1454113458, 15) + iA224;
        int iA260 = a(iA223, 10);
        int iA261 = a(((iA224 + e(iA259, iA257, iA260)) + this.i[5]) - 1454113458, 5) + iA258;
        int iA262 = a(iA257, 10);
        int iA263 = a(((iA258 + e(iA261, iA259, iA262)) + this.i[9]) - 1454113458, 11) + iA260;
        int iA264 = a(iA259, 10);
        int iA265 = a(((iA260 + e(iA263, iA261, iA264)) + this.i[7]) - 1454113458, 6) + iA262;
        int iA266 = a(iA261, 10);
        int iA267 = a(((iA262 + e(iA265, iA263, iA266)) + this.i[12]) - 1454113458, 8) + iA264;
        int iA268 = a(iA263, 10);
        int iA269 = a(((iA264 + e(iA267, iA265, iA268)) + this.i[2]) - 1454113458, 13) + iA266;
        int iA270 = a(iA265, 10);
        int iA271 = a(((iA266 + e(iA269, iA267, iA270)) + this.i[10]) - 1454113458, 12) + iA268;
        int iA272 = a(iA267, 10);
        int iA273 = a(((iA268 + e(iA271, iA269, iA272)) + this.i[14]) - 1454113458, 5) + iA270;
        int iA274 = a(iA269, 10);
        int iA275 = a(((iA270 + e(iA273, iA271, iA274)) + this.i[1]) - 1454113458, 12) + iA272;
        int iA276 = a(iA271, 10);
        int iA277 = a(((iA272 + e(iA275, iA273, iA276)) + this.i[3]) - 1454113458, 13) + iA274;
        int iA278 = a(iA273, 10);
        int iA279 = a(((iA274 + e(iA277, iA275, iA278)) + this.i[8]) - 1454113458, 14) + iA276;
        int iA280 = a(iA275, 10);
        int iA281 = a(((iA276 + e(iA279, iA277, iA280)) + this.i[11]) - 1454113458, 11) + iA278;
        int iA282 = a(iA277, 10);
        int iA283 = a(((iA278 + e(iA281, iA279, iA282)) + this.i[6]) - 1454113458, 8) + iA280;
        int iA284 = a(iA279, 10);
        int iA285 = a(((iA280 + e(iA283, iA281, iA284)) + this.i[15]) - 1454113458, 5) + iA282;
        int iA286 = a(iA281, 10);
        int iA287 = a(((iA282 + e(iA285, iA283, iA286)) + this.i[13]) - 1454113458, 6) + iA284;
        int iA288 = a(iA283, 10);
        int iA289 = a(iA252 + a(iA255, iA253, iA256) + this.i[12], 8) + iA254;
        int iA290 = a(iA253, 10);
        int iA291 = a(iA254 + a(iA289, iA255, iA290) + this.i[15], 5) + iA256;
        int iA292 = a(iA255, 10);
        int iA293 = a(iA256 + a(iA291, iA289, iA292) + this.i[10], 12) + iA290;
        int iA294 = a(iA289, 10);
        int iA295 = a(iA290 + a(iA293, iA291, iA294) + this.i[4], 9) + iA292;
        int iA296 = a(iA291, 10);
        int iA297 = a(iA292 + a(iA295, iA293, iA296) + this.i[1], 12) + iA294;
        int iA298 = a(iA293, 10);
        int iA299 = a(iA294 + a(iA297, iA295, iA298) + this.i[5], 5) + iA296;
        int iA300 = a(iA295, 10);
        int iA301 = a(iA296 + a(iA299, iA297, iA300) + this.i[8], 14) + iA298;
        int iA302 = a(iA297, 10);
        int iA303 = a(iA298 + a(iA301, iA299, iA302) + this.i[7], 6) + iA300;
        int iA304 = a(iA299, 10);
        int iA305 = a(iA300 + a(iA303, iA301, iA304) + this.i[6], 8) + iA302;
        int iA306 = a(iA301, 10);
        int iA307 = a(iA302 + a(iA305, iA303, iA306) + this.i[2], 13) + iA304;
        int iA308 = a(iA303, 10);
        int iA309 = a(iA304 + a(iA307, iA305, iA308) + this.i[13], 6) + iA306;
        int iA310 = a(iA305, 10);
        int iA311 = a(iA306 + a(iA309, iA307, iA310) + this.i[14], 5) + iA308;
        int iA312 = a(iA307, 10);
        int iA313 = a(iA308 + a(iA311, iA309, iA312) + this.i[0], 15) + iA310;
        int iA314 = a(iA309, 10);
        int iA315 = a(iA310 + a(iA313, iA311, iA314) + this.i[3], 13) + iA312;
        int iA316 = a(iA311, 10);
        int iA317 = a(iA312 + a(iA315, iA313, iA316) + this.i[9], 11) + iA314;
        int iA318 = a(iA313, 10);
        int iA319 = a(iA314 + a(iA317, iA315, iA318) + this.i[11], 11) + iA316;
        int iA320 = a(iA315, 10) + iA285 + this.e;
        this.e = this.f + iA288 + iA318;
        this.f = this.g + iA286 + iA316;
        this.g = this.h + iA284 + iA319;
        this.h = this.d + iA287 + iA317;
        this.d = iA320;
        this.j = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.i;
            if (i6 == iArr.length) {
                return;
            }
            iArr[i6] = 0;
            i6++;
        }
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "RIPEMD160";
    }

    public f7(f7 f7Var) {
        super(f7Var);
        this.i = new int[16];
        a(f7Var);
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(byte[] bArr, int i) {
        int[] iArr = this.i;
        int i2 = this.j;
        int i3 = i2 + 1;
        this.j = i3;
        iArr[i2] = ((bArr[i + 3] & UnsignedBytes.MAX_VALUE) << 24) | (bArr[i] & UnsignedBytes.MAX_VALUE) | ((bArr[i + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i + 2] & UnsignedBytes.MAX_VALUE) << 16);
        if (i3 == 16) {
            f();
        }
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(long j) {
        if (this.j > 14) {
            f();
        }
        int[] iArr = this.i;
        iArr[14] = (int) ((-1) & j);
        iArr[15] = (int) (j >>> 32);
    }

    public final void a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    @Override // com.eidlink.idocr.e.a7, com.eidlink.idocr.e.k6
    public void a() {
        super.a();
        this.d = 1732584193;
        this.e = -271733879;
        this.f = -1732584194;
        this.g = 271733878;
        this.h = -1009589776;
        this.j = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.i;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        a((f7) kkVar);
    }
}

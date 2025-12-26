package com.example.vibetify

data class Sarki(val sanatciVeIsim: String, val resimId: Int, val muzikDosyasi: Int, val sozler: String)

object SarkiVerisi {

    fun getSarkiListesi(gelenmod: String): ArrayList<Sarki> {
        val sarkiListesi = ArrayList<Sarki>()

when (gelenmod) {
    "dalgin" -> {
        sarkiListesi.add(Sarki("Funda Arar - Hafıza", R.drawable.hafiza_resim, R.raw.hafiza_funda_arar, "Sen uyuyor musun? uyuma, uyuma\n" +
                "Kalk, cesur ol biraz gel yanıma, yanıma\n" +
                "En azından hissedersin belkide bu şarkıyla\n" +
                "Gördüğün rüya bölünür oof\n" +
                "Daha önce ölmüş olsam, inan bana\n" +
                "Senle tekrar ölünür, ölünür\n" +
                "Hiç atası yok başkasına\n" +
                "Kalbim ait oldu belkide bir tek sana, sana\n" +
                "Hiç arası yok ayrılıkla\n" +
                "O lafı duymak istemem ki asla bir daha, bir daha\n" +
                "Hiç anısı yok başkasıyla\n" +
                "Sanki herşey birden gitti nerde hafıza, hafıza\n" +
                "Bi kaçası yok Allah Allah\n" +
                "Yoksa senle burdan gider miyiz sonsuza? sonsuza\n" +
                "Sağ, tarafa herkes sen soluma, kalbin yanına\n" +
                "Aşk, itiyor bizi bu duruma, onu suçlama\n" +
                "En azından hissedersin belkide bu şarkıyla\n" +
                "Gördüğün rüya bölünür of\n" +
                "Daha önce ölmüş olsam, inan bana\n" +
                "Senle tekrar ölünür, ölünür\n" +
                "Hiç atası yok başkasına\n" +
                "Kalbim ait oldu belkide bir tek sana, sana\n" +
                "Hiç arası yok ayrılıkla\n" +
                "O lafı duymak istemem ki asla bir daha, bir daha\n" +
                "Hiç anısı yok başkasıyla\n" +
                "Sanki herşey birden gitti nerde hafıza, hafıza\n" +
                "Bi kaçası yok Allah Allah\n" +
                "Yoksa senle burdan gider miyiz sonsuza? sonsuza"))
        sarkiListesi.add(Sarki("Hande Ünsal - Sen Yokken", R.drawable.sen_yokken_resim, R.raw.sen_yokken_hande_unsal, "Tadı kalmadı hiç\n" +
                "Ne sabahın, ne hayatın\n" +
                "Gün, gün azaldım\n" +
                "Sonum er ya da geç\n" +
                "Yine yollar, uçurumlar\n" +
                "Derin, derin\n" +
                "Nasıl atlatılır ki bitmeyen bir afet\n" +
                "Acında bile var görülmemiş zarafet\n" +
                "Yokluğunun her anı sanki kıyamet\n" +
                "Bir yolu varsa hadi vazgeç\n" +
                "Doldurdum yine sana bu gözleri\n" +
                "Söndürdüm yakıp yakıp o günleri\n" +
                "Kayboldum adımı koydular deli\n" +
                "Sen yokken kimse tutamıyor beni\n" +
                "Doldurdum yine sana bu gözleri\n" +
                "Söndürdüm yakıp yakıp o günleri\n" +
                "Kayboldum adımı koydular deli\n" +
                "Sen yokken kimse tutamıyor beni\n" +
                "Söndürdüm, ah söndürdüm\n" +
                "Nasıl atlatılır ki bitmeyen bir afet\n" +
                "Acında bile var görülmemiş zarafet\n" +
                "Yokluğunun her anı sanki kıyamet\n" +
                "Bir yolu varsa hadi vazgeç\n" +
                "Doldurdum yine sana bu gözleri\n" +
                "Söndürdüm yakıp yakıp o günleri\n" +
                "Kayboldum adımı koydular deli\n" +
                "Sen yokken kimse tutamıyor beni\n" +
                "Doldurdum yine sana bu gözleri\n" +
                "Söndürdüm yakıp yakıp o günleri\n" +
                "Kayboldum adımı koydular deli\n" +
                "Sen yokken"))
        sarkiListesi.add(Sarki("Murat Boz - Adını Bilen Yazsın", R.drawable.adini_bilen_yazsin_resim, R.raw.adini_bilen_yazsin_murat_boz, "Sevdik, sevildik, alıştık ve ayrıldık\n" +
                "Biz aşkı meğer bi' oyun sandık\n" +
                "Bu yalancı baharda ikimizde yanıldık\n" +
                "Ama en güzel yerinde yarım kaldık\n" +
                "Sevdik, sevildik, alıştık ve ayrıldık\n" +
                "Biz aşkı meğer bi' oyun sandık\n" +
                "Bu yalancı baharda ikimizde yanıldık\n" +
                "Ama en güzel yerinde yarım kaldık\n" +
                "Hadi gel bi' kibrit çak şu kalbim alev alev yansın\n" +
                "Sana alev alev yansın, bana külleri kalsın\n" +
                "Neye doğru baksam orda hep sen varsın\n" +
                "Bu sensiz hallerimi adını bilen yazsın\n" +
                "Hadi gel bi' kibrit çak şu kalbim alev alev yansın\n" +
                "Sana alev alev yansın, bana külleri kalsın\n" +
                "Neye doğru baksam orda hep sen varsın\n" +
                "Bu sensiz hallerimi adını bilen yazsın\n" +
                "Sevdik, sevildik, alıştık ve ayrıldık\n" +
                "Biz aşkı meğer bi' oyun sandık\n" +
                "Bu yalancı baharda ikimizde yanıldık\n" +
                "Ama en güzel yerinde yarım kaldık\n" +
                "Hadi gel bi' kibrit çak şu kalbim alev alev yansın\n" +
                "Sana alev alev yansın, bana külleri kalsın\n" +
                "Neye doğru baksam orda hep sen varsın\n" +
                "Bu sensiz hallerimi adını bilen yazsın\n" +
                "Hadi gel bi' kibrit çak şu kalbim alev alev yansın\n" +
                "Sana alev alev yansın, bana külleri kalsın\n" +
                "Neye doğru baksam orda hep sen varsın\n" +
                "Bu sensiz hallerimi adını bilen yazsın\n" +
                "Hadi gel bi' kibrit çak şu kalbim alev alev yansın\n" +
                "Sana alev alev yansın, bana külleri kalsın\n" +
                "Neye doğru baksam orda hep sen varsın\n" +
                "Bu sensiz hallerimi adını bilen yazsın"))
        sarkiListesi.add(Sarki("Cem Belevi - Bundan Sonra", R.drawable.bundan_sonra_resim, R.raw.bundan_sonra_cem_belevi, "Bi' gün özlersen kimse duymasın\n" +
                "Unut gitsin gözlerin dolmasın\n" +
                "Gizle yaşlarını, içine aksın\n" +
                "Her şeye rağmen iyi ki oldun, iyi ki varsın\n" +
                "\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten, bundan sonra\n" +
                "\n" +
                "Adım bir yerde geçerse tanıma\n" +
                "Dostlardan selamı da yollama\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten bundan sonra\n" +
                "\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten bundan sonra\n" +
                "\n" +
                "Bi' gün özlersen kimse duymasın\n" +
                "Unut gitsin gözlerin dolmasın\n" +
                "Gizle yaşlarını, içine aksın\n" +
                "Her şeye rağmen iyi ki oldun, iyi ki varsın\n" +
                "\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten, bundan sonra\n" +
                "\n" +
                "Adım bir yerde geçerse tanıma\n" +
                "Dostlardan selamı da yollama\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten bundan sonra\n" +
                "\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten bundan sonra\n" +
                "\n" +
                "Adım bir yerde geçerse tanıma\n" +
                "Dostlardan selamı da yollama\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten bundan sonra\n" +
                "\n" +
                "Aklına birden gelirsem arama\n" +
                "Ben zaten aramam\n" +
                "Ben zaten bundan sonra"))
        sarkiListesi.add(Sarki("Barış Akarsu - Resimdeki Gözyaşları", R.drawable.resimdeki_gozyaslarin_resim, R.raw.resimdeki_gozyaslarin_baris_akarsu, "Birgün belki hayattan\n" +
                "Geçmişteki günlerden\n" +
                "Bir teselli ararsın\n" +
                "Bak o zaman resmime\n" +
                "Gör akan o yaşları\n" +
                "Benden sana son kalan\n" +
                "Bir küçük resim şimdi\n" +
                "Cevap veremez ama\n" +
                "Ağlar yalnızlığına\n" +
                "Ve işte arda kalan\n" +
                "Bir avuç anı şimdi\n" +
                "Koyup da bir başına\n" +
                "Bırakıp gittin beni\n" +
                "Birgün belki hayattan\n" +
                "Geçmişteki günlerden\n" +
                "Bir teselli arasın\n" +
                "Bak o zaman resmime\n" +
                "Sen yalnız değilsin\n" +
                "Biliyorum nerdesin\n" +
                "Bu üzerdi beni\n" +
                "Yaşasaydın ve görseydin\n" +
                "Birgün belki hayattan\n" +
                "Geçmişteki günlerden\n" +
                "Bir teselli arasın\n" +
                "Bak o zaman resmime\n" +
                "Gör akan o yaşları"))
        sarkiListesi.add(Sarki("Erol Evgin - Aldım Başımı", R.drawable.aldim_basimi_resim, R.raw.aldim_basimi_erol_evgin, "Her kelime yalan\n" +
                "Her yürek vefasız\n" +
                "Can üzgün, perişan\n" +
                "Can suskun, kararsız\n" +
                "Çek git diyor şeytan\n" +
                "Git sessiz sedasız\n" +
                "Ve gittiğin zaman\n" +
                "Sanma ki ağlayıp sızlarlar ardından\n" +
                "Ben bu dünyadan, dosttan düşmandan\n" +
                "Aldım payımı gidiyorum\n" +
                "Günahlarımla, sevaplarımla\n" +
                "Aldım başımı gidiyorum\n" +
                "Gitgide yüreğime\n" +
                "İnce bir sızı girse\n" +
                "Gizli bir ateş beni\n" +
                "Yaksa da gidiyorum\n" +
                "Ben bu hayattan, aşktan sevdadan\n" +
                "Aldım payımı gidiyorum\n" +
                "Günahlarımla, sevaplarımla\n" +
                "Aldım başımı gidiyorum\n" +
                "Her duygu yıpranmış\n" +
                "Her bakış anlamsız\n" +
                "Can bıkmış usanmış\n" +
                "Can çökmüş zamansız\n" +
                "Çek git diyor şeytan\n" +
                "Git sessiz sedasız\n" +
                "Ve gittiğin zaman\n" +
                "Sanma ki bir kal diyen çıkar ardından\n" +
                "Ben bu dünyadan, dosttan düşmandan\n" +
                "Aldım payımı gidiyorum\n" +
                "Günahlarımla, sevaplarımla\n" +
                "Aldım başımı gidiyorum\n" +
                "Gitgide yüreğime\n" +
                "İnce bir sızı girse\n" +
                "Gizli bir ateş beni\n" +
                "Yaksa da gidiyorum\n" +
                "Ben bu hayattan, aşktan sevdadan\n" +
                "Aldım payımı gidiyorum\n" +
                "Günahlarımla, sevaplarımla\n" +
                "Aldım başımı gidiyorum\n" +
                "Ben bu hayattan, aşktan sevdadan\n" +
                "Aldım payımı gidiyorum\n" +
                "Günahlarımla, sevaplarımla\n" +
                "Aldım başımı gidiyorum"))
        sarkiListesi.add(Sarki("Ferdi Özbeğen - Bunca Güzel İçinde", R.drawable.bunca_guzel_icinde_resim, R.raw.bunca_guzel_icinde_ferdi_ozbegen, "Bunca güzel içinde birisi var ki\n" +
                "Bana sevgiyle bakışı başka\n" +
                "Bunca güzel içinde birisi var ki\n" +
                "Bana sevgiyle bakışı başka\n" +
                "Kalbimde yer eden çok oldu ama\n" +
                "Onun şu gönlümü yakışı başka\n" +
                "Kalbimde yer eden çok oldu ama\n" +
                "Onun şu gönlümü yakışı başka\n" +
                "Kışımı bahara döndürdü benim\n" +
                "Sanki bir kısmeti tutuyor elim\n" +
                "Kabına sığmayan, coşan bir selin\n" +
                "Benimle çağlayıp akışı başka\n" +
                "Kabına sığmayan, coşan bir selin\n" +
                "Benimle çağlayıp akışı başka\n" +
                "Simsiyah saçları okşanmak ister\n" +
                "Bağrunda gülleri koklanmak ister\n" +
                "Simsiyah saçları okşanmak ister\n" +
                "Bağrunda gülleri koklanmak ister\n" +
                "Bir altın kalbi var, saklanmak ister\n" +
                "Cana can katıp da atışı başka\n" +
                "Bir altın kalbi var, saklanmak ister\n" +
                "Cana can katıp da atışı başka\n" +
                "Kışımı bahara döndürdü benim\n" +
                "Sanki bir kısmeti tutuyor elim\n" +
                "Kabına sığmayan, coşan bir selin\n" +
                "Benimle çağlayıp akışı başka\n" +
                "Kabına sığmayan, coşan bir selin\n" +
                "Benimle çağlayıp akışı başka\n" +
                "Benimle çağlayıp akışı başka"))
        sarkiListesi.add(Sarki("Blok3 - Napıyosun Mesela", R.drawable.napiyosun_mesela_resim, R.raw.napiyosun_mesela_blok3, "N'apıyo'sun mesela, ha?\n" +
                "Mesela kiminlesin ki şu an?\n" +
                "Sen bana bela gibi bi' şeysin\n" +
                "Ama hoş da bi' havan var\n" +
                "Çok güzelsin ama sana inanamam\n" +
                "N'apıyo'sun mesela, ha?\n" +
                "Mesela kiminlesin ki şu an?\n" +
                "Sen bana bela gibi bi' şeysin\n" +
                "Ama hoş da bi' havan var\n" +
                "Çok güzelsin ama sana inanamam\n" +
                "N'apıyo'sun mesela?\n" +
                "Yaşayamadıklarımız içimde hapsolmuş, bebeğim\n" +
                "Seninle konuşamadıklarımız\n" +
                "Daha çok şey var da \"Kader\" diyelim\n" +
                "Diyo'duk, \"Konuşmasak da biz anlaşırız\"\n" +
                "Ahirette mi hesaplaşırız? Of\n" +
                "Ama şimdi denk gelirsek selamlaşırız\n" +
                "Seni ner'den gördüm, ner'den sevdim, ner'den tanıdım ben?\n" +
                "Bu ner'den çıktı? Tutulduk işte bak durup dururken\n" +
                "(Seni ner'den gördüm, ner'den sevdim, ner'den tanıdım ben?)\n" +
                "(Bu ner'den çıktı? Tutulduk işte bak durup dururken)\n" +
                "N'apıyo'sun mesela, ha?\n" +
                "Mesela kiminlesin ki şu an?\n" +
                "Sen bana bela gibi bi' şeysin\n" +
                "Ama hoş da bi' havan var\n" +
                "Çok güzelsin ama sana inanamam\n" +
                "N'apıyo'sun mesela, ha?\n" +
                "Mesela kiminlesin ki şu an?\n" +
                "Sen bana bela gibi bi' şeysin\n" +
                "Ama hoş da bi' havan var\n" +
                "Çok güzelsin ama sana inanamam\n" +
                "N'apıyo'sun mesela?\n" +
                "Kiminlesin ki şu an?\n" +
                "Gibi bi' şeysin ama\n" +
                "Ama inanamam"))
        sarkiListesi.add(Sarki("Sezen Aksu - Hoşgeldin", R.drawable.hos_geldin_resim, R.raw.hos_geldin_sezen_aksu, "Hiç ummazdım\n" +
                "Oldu sonbaharda\n" +
                "Hediye gibi geldin\n" +
                "Hoş geldin\n" +
                "\n" +
                "Seyirlik değil ömürlük olsun\n" +
                "Dilerim bu defa bu son olsun\n" +
                "Seyirlik değil ömürlük olsun\n" +
                "Bir yastıkta nasip olsun\n" +
                "\n" +
                "Gel koynuma\n" +
                "Gel oynuma\n" +
                "Gel akşam gözlü esmer\n" +
                "\n" +
                "Safa geldin son ihtimalim\n" +
                "Bi sana kalmış halim\n" +
                "Hoş geldin\n" +
                "\n" +
                "Seyirlik değil ömürlük olsun\n" +
                "Dilerim bu defa bu son olsun\n" +
                "Seyirlik değil ömürlük olsun\n" +
                "Bir yastıkta nasip olsun\n" +
                "\n" +
                "Gel koynuma\n" +
                "Gel oynuma\n" +
                "Gel akşam gözlü esmer\n" +
                "\n" +
                "Gel koynuma\n" +
                "Gel oynuma\n" +
                "Gel akşam gözlü esmer"))
        sarkiListesi.add(Sarki("Bengü - Yaralı", R.drawable.yarali_resim, R.raw.yarali_bengu, "Sormuyor hatırımı, çalmıyor hiç kapım\n" +
                "Hanidir bekliyorum, bi' haber yok\n" +
                "Kalbimde gizli yara, kalmadı aklım\n" +
                "Güç bela kendimi dışarı attım\n" +
                "Bendeki bu durumu, yakmışım gururunu\n" +
                "Buldum da sorununu yakışmadı çözümü\n" +
                "Kendimden vazgeçerim, her rüzgârdan geçerim\n" +
                "Bi' tek onun meltemi bulmuştu şu özümü\n" +
                "Öyle bi' baktı yüzüme giderken yaralı yaralı\n" +
                "Ben ömrümde bu kadar yıkılmamıştım\n" +
                "O an aşk öyle bir tutuşturuyor adamı\n" +
                "Ben dünyaya bu kadar sıkışmamıştım\n" +
                "Öyle bi' baktı yüzüme giderken yaralı yaralı\n" +
                "Ben ömrümde bu kadar yıkılmamıştım\n" +
                "O an aşk öyle bir tutuşturuyor adamı\n" +
                "Ben dünyaya bu kadar sıkışmamıştım\n" +
                "Ben kimseye böyle yakışmamıştım\n" +
                "Sormuyor hatırımı, çalmıyor hiç kapım\n" +
                "Hanidir bekliyorum, bi' haber yok\n" +
                "Kalbimde gizli yara, kalmadı aklım\n" +
                "Güç bela kendimi dışarı attım\n" +
                "Bendeki bu durumu, yakmışım gururunu\n" +
                "Buldum da sorununu yakışmadı çözümü\n" +
                "Kendimden vazgeçerim, her rüzgârdan geçerim\n" +
                "Bi' tek onun meltemi bulmuştu şu özümü\n" +
                "Öyle bi' baktı yüzüme giderken yaralı yaralı\n" +
                "Ben ömrümde bu kadar yıkılmamıştım\n" +
                "O an aşk öyle bir tutuşturuyor adamı\n" +
                "Ben dünyaya bu kadar sıkışmamıştım\n" +
                "Öyle bi' baktı yüzüme giderken yaralı yaralı\n" +
                "Ben ömrümde bu kadar yıkılmamıştım\n" +
                "O an aşk öyle bir tutuşturuyor adamı\n" +
                "Ben dünyaya bu kadar sıkışmamıştım\n" +
                "Ben kimseye böyle yakışmamıştım\n" +
                "Öyle bi' baktı yüzüme giderken yaralı yaralı\n" +
                "Ben ömrümde bu kadar yıkılmamıştım\n" +
                "O an aşk öyle bir tutuşturuyor adamı\n" +
                "Ben dünyaya bu kadar sıkışmamıştım\n" +
                "Ben kimseye böyle yakışmamıştım"))
        sarkiListesi.add(Sarki("Yüzyüzeyken Konuşuruz - Kaş", R.drawable.kas_resim, R.raw.kas_yuzyuzeyken_konusuruz, "Aklıma sen gelirdin, sığmazdın kilo verirdin\n" +
                "Yorgun gece sabahında, evimde çıplak gezerdin ya\n" +
                "Bana bakıp \"Biraz daha bekler misin?\" demiştin\n" +
                "Ben sana \"Hayır. Benim işim daha acele\" demiştim ya\n" +
                "Yine gitsek ya kaşa, otursak bi taşa\n" +
                "Ağaçlara hayranca baksak\n" +
                "Bir gece çat diye yollara düşsek, bi' şeyler çözsek\n" +
                "Daha başka olur kaş, bambaşka olur kaş\n" +
                "İşte o zaman bir taş, tam olarak bir taş\n" +
                "Olur, olur, olur\n" +
                "Dün akşam bi' kız görmüştüm, bi' dostun doğum günüydü\n" +
                "Ben öyle göz görmemiştim, sanki üç günlük ölüydü\n" +
                "Üstünde güller açmıştı, dostlarım hep taşlanmıştı\n" +
                "Gençken güzel olan kızlar, hep çok çirkin yaşlanmıştı\n" +
                "Ay ay ay ay ay ay ay ay\n" +
                "Yine gitsek ya kaşa, otursak bi taşa\n" +
                "Ağaçlara hayranca baksak\n" +
                "Bir gece çat diye yollara düşsek, bi' şeyler çözsek\n" +
                "Daha başka olur kaş, bambaşka olur kaş\n" +
                "Işte o zaman bir taş, tam olarak bir taş\n" +
                "Olur, olur, olur, olur, olur"))
        sarkiListesi.add(Sarki("Emre Kaya - Toz", R.drawable.toz_resim, R.raw.toz_emre_kaya, "Verdiğin bütün sözler yerini hiç bulmadı\n" +
                "Bu olanlar sana hiç yakışmadı\n" +
                "Söylediklerinle yaptığın işler hiç uymadı\n" +
                "Kazanan sence şimdi kim, sormalı\n" +
                "Verdiğin bütün sözler yerini hiç bulmadı\n" +
                "Bu olanlar sana hiç yakışmadı\n" +
                "Söylediklerinle yaptığın işler hiç uymadı\n" +
                "Kazanan sence şimdi kim, sormalı\n" +
                "Bir lafınla yanına uçarak geldiğim o günler nerede\n" +
                "Bi' önemi kalmadı\n" +
                "Biraz masum, ihtiras dolu sarmaşıklar gibi\n" +
                "Aşk dediğin ömürlük olmalı\n" +
                "Yalanlar üstüne kazınmış bi' aşkmış seninkisi\n" +
                "Nasıl bir başkası olur, ne vermedim ne yetmedi?\n" +
                "İnkâr etme ne olur, yalan mıydı söyle hadi\n" +
                "O tozlu yollardan nasıl geçer çok seven biri?\n" +
                "Yalanlar üstüne kazınmış bi' aşkmış seninkisi\n" +
                "Nasıl bir başkası olur, ne vermedim ne yetmedi?\n" +
                "İnkâr etme ne olur, yalan mıydı söyle hadi\n" +
                "O tozlu yollardan nasıl geçer çok seven biri?\n" +
                "Verdiğin bütün sözler yerini hiç bulmadı\n" +
                "Bu olanlar sana hiç yakışmadı\n" +
                "Söylediklerinle yaptığın işler hiç uymadı\n" +
                "Kazanan sence şimdi kim, sormalı\n" +
                "Bir lafınla yanına uçarak geldiğim o günler nerede\n" +
                "Bi' önemi kalmadı\n" +
                "Biraz masum, ihtiras dolu sarmaşıklar gibi\n" +
                "Aşk dediğin ömürlük olmalı\n" +
                "Yalanlar üstüne kazınmış bi' aşkmış seninkisi\n" +
                "Nasıl bir başkası olur, ne vermedim ne yetmedi?\n" +
                "İnkâr etme ne olur, yalan mıydı söyle hadi\n" +
                "O tozlu yollardan nasıl geçer çok seven biri?\n" +
                "Yalanlar üstüne kazınmış bi' aşkmış seninkisi\n" +
                "Nasıl bir başkası olur, ne vermedim ne yetmedi?\n" +
                "İnkâr etme ne olur, yalan mıydı söyle hadi\n" +
                "O tozlu yollardan nasıl geçer çok seven biri?\n" +
                "Yalanlar üstüne kazınmış bi' aşkmış seninkisi\n" +
                "Nasıl bir başkası olur, ne vermedim ne yetmedi?\n" +
                "İnkâr etme ne olur, yalan mıydı söyle hadi\n" +
                "O tozlu yollardan nasıl geçer çok seven biri?"))
    }
    "mutlu" -> {
        sarkiListesi.add(Sarki("Yalın - Keyfi Yolunda", R.drawable.keyfi_yolunda_resim, R.raw.keyfi_yolunda_aski_sonunda_yalin, "Gözlerim gözlerine açılıyor\n" +
                "Başka manzara istemem ki ben\n" +
                "Muhabbeti ruhumu bahara götürüyor\n" +
                "Aşk hikayeme dur diyemem ben\n" +
                "\n" +
                "Geceleri uyurken sen\n" +
                "Sabahı zor getiren ben\n" +
                "Şarkılar susuyorken\n" +
                "Şarkılar yazdıran sen\n" +
                "\n" +
                "Eve senle dönüyorsam\n" +
                "Evden senle çıkıyorsam\n" +
                "Aklımı alamıyorsam\n" +
                "Aşksın\n" +
                "\n" +
                "Eve senle dönüyorsam\n" +
                "Evden senle çıkıyorsam\n" +
                "Yinede doyamıyorsam\n" +
                "Aşksın\n" +
                "\n" +
                "Ellerim ellerine kavuşuyor\n" +
                "Başka mevsime yaz diyemem ben\n" +
                "Esiyor aşkın rüzgarı\n" +
                "Kalbime esiyor\n" +
                "Bir güneş düşün hiç gitmiyor\n" +
                "\n" +
                "Geceleri uyurken sen\n" +
                "Sabahı zor getiren ben\n" +
                "Şarkılar susuyorken\n" +
                "Şarkılar yazdıran sen\n" +
                "\n" +
                "Eve senle dönüyorsam\n" +
                "Evden senle çıkıyorsam\n" +
                "Aklımı alamıyorsam\n" +
                "Aşksın\n" +
                "\n" +
                "Eve senle dönüyorsam\n" +
                "Evden senle çıkıyorsam\n" +
                "Yinede doyamıyorsam\n" +
                "Aşksın\n" +
                "\n" +
                "Keyfi yolunda aşkı sonunda"))
        sarkiListesi.add(Sarki("Mabel Matiz - A Canım", R.drawable.a_canim_resim, R.raw.a_canim_mabel_matiz, "Sana öyle dargınım ki, oh\n" +
                "Hisler içimde karışıyor\n" +
                "Kendimi bile beğenmiyorum, oh\n" +
                "Şeytanım şuurumla savaşıyor\n" +
                "Hissediyorsan sen de bi' dökül o zaman\n" +
                "Evimden, yurdumdan mı kovuca'n?\n" +
                "Akmıyorsa benden bu kadar o zaman\n" +
                "Elinle koysan da bulunmam\n" +
                "A canım, ben de beşerim bak\n" +
                "Sazımın telleri toprak\n" +
                "Beni baştan bi' çıkarırsan\n" +
                "Nasıl yandık, haberin yok\n" +
                "Seviyorsun, sevmiyorsun\n" +
                "Sevdalık bunun neresinde?\n" +
                "Kantar hep kendinden mi yana?\n" +
                "Har vurup harman savurduğun hâlde\n" +
                "Hissediyorsan sen de bi' dökül o zaman\n" +
                "Evimden, yurdumdan mı kovuca'n?\n" +
                "Akmıyorsa benden bu kadar o zaman\n" +
                "Elinle koysan da bulunmam\n" +
                "A canım, ben de beşerim bak\n" +
                "Sazımın telleri toprak\n" +
                "Beni baştan bi' çıkarırsan\n" +
                "Nasıl yandık, haberin yok\n" +
                "Geldim üryan, yangın her yan\n" +
                "Kırıldı aynam, görecek mi?\n" +
                "Aşk ile terli bu hayvan\n" +
                "Desturla öğrenecek mi?\n"))
        sarkiListesi.add(Sarki("Nesrin Sipahi - Aşkın Kanunu", R.drawable.askin_kanunu_resim, R.raw.askin_kanunu_nesrin_sipahi, "Aşkın kanununu yazsam yeniden\n" +
                "Kimi ümitleri yel alır gider\n" +
                "Aşkın kanununu yazsam yeniden\n" +
                "Kimi ümitleri yel alır gider\n" +
                "Kimi benim gibi sever gönülden\n" +
                "Kimi senin gibi el olur gider\n" +
                "Kimi benim gibi sever gönülden\n" +
                "Kimi senin gibi el olur gider\n" +
                "La la la la la, la la la la\n" +
                "Ha ha ha ha\n" +
                "La la la la\n" +
                "Ha ha ha ha\n" +
                "La la la la\n" +
                "Dünyanın bir yazı, bir kışı vardır\n" +
                "Her yolun bir sonu, bir başı vardır\n" +
                "Dünyanın bir yazı, bir kışı vardır\n" +
                "Her yolun bir sonu, bir başı vardır\n" +
                "Her aşkın sonunda gözyaşı vardır\n" +
                "Akar damla damla sel olur gider\n" +
                "Her aşkın sonunda gözyaşı vardır\n" +
                "Akar damla damla sel olur gider\n" +
                "La la la la la, la la la la\n" +
                "Ha ha ha ha\n" +
                "La la la la\n" +
                "La la la la la, la la la la\n" +
                "Boş yere bekleme, geçen günleri\n" +
                "Böyledir ne yazık, ezelden beri\n" +
                "Boş yere bekleme, geçen günleri\n" +
                "Böyledir ne yazık, ezelden beri\n" +
                "Kimi benim gibi sever gönülden\n" +
                "Kimi senin gibi el olur gider\n" +
                "Kimi benim gibi sever gönülden\n" +
                "Kimi senin gibi el olur gider\n" +
                "La la la la la, la la la la\n" +
                "Ha ha ha ha\n" +
                "La la la la\n" +
                "Ha ha ha ha\n" +
                "La la la la"))
        sarkiListesi.add(Sarki("Yalın - Aşkta Telafi Olmaz", R.drawable.askta_telafi_olmaz_resim, R.raw.askta_telafi_olmaz_yalin, "Bittiyse söyle yok yere savaşmayalım\n" +
                "Canın cekmiyorsa o yılları boşuna harcamayalım\n" +
                "Bittiyse söyle sevgili rolü oynamayalım\n" +
                "Aramız karalanmışsa aşkım boşuna kandırmayalım\n" +
                "\n" +
                "Yakmam resimleri, odama ışık yaparım emin ol\n" +
                "Bu hayat biterken de aklımda hep sen olacaksın\n" +
                "\n" +
                "Zorlama gözyaşını akmaz\n" +
                "Mecburen üzüntü olmaz\n" +
                "Bana bir borcun yok\n" +
                "Aşkta telafi olmaz\n" +
                "..."))
        sarkiListesi.add(Sarki("Güliz Ayla - Gelsin Öpsün", R.drawable.gelsin_opsun_kalbimi_resim, R.raw.gelsin_opsun_kalbimi_guliz_ayla, "Hava buz, üşüdüm, aç kapıyı\n" +
                "Ellerin ısıtsın yanağımı\n" +
                "Hani bi' film izlemiştik ya\n" +
                "Mutlu sonlu, aşklı meşkli\n" +
                "Öyle geçirelim bu kışı\n" +
                "Âşık mıdır aşkın tek zanlısı?\n" +
                "Suçlu günah mı, yoksa günahkâr mı?\n" +
                "Hani o gün buluştuk ya\n" +
                "Siyah bi' beren vardı\n" +
                "Gittim aldım aynısını\n" +
                "Hadi yolla kalbini\n" +
                "Gelsin öpsün kalbimi\n" +
                "Daha yaklaş, evet, biraz cesaret\n" +
                "Bu bizde var elbet, bilmiyoruz mu ki?\n" +
                "Yolla, yolla kalbini\n" +
                "Gelsin öpsün kalbimi\n" +
                "Daha yaklaş, evet, biraz cesaret\n" +
                "Bu bizde var elbet, bilmiyoruz mu ki?\n" +
                "Hava buz, üşüdüm, aç kapıyı\n" +
                "Ellerin ısıtsın yanağımı\n" +
                "Hani bi' film izlemiştik ya\n" +
                "Mutlu sonlu, aşklı meşkli\n" +
                "Öyle geçirelim bu kışı\n" +
                "Âşık mıdır aşkın tek zanlısı?\n" +
                "Suçlu günah mı, yoksa günahkâr mı?\n" +
                "Hani o gün buluştuk ya\n" +
                "Siyah bi' beren vardı\n" +
                "Gittim aldım aynısını\n" +
                "Hadi yolla kalbini\n" +
                "Gelsin öpsün kalbimi\n" +
                "Daha yaklaş, evet, biraz cesaret\n" +
                "Bu bizde var elbet, bilmiyoruz mu ki?\n" +
                "Yolla, yolla kalbini\n" +
                "Gelsin öpsün kalbimi\n" +
                "Daha yaklaş, evet, biraz cesaret\n" +
                "Bu bizde var elbet, bilmiyoruz mu ki?\n" +
                "Yolla, yolla kalbini\n" +
                "Gelsin öpsün kalbimi\n" +
                "Daha yaklaş, evet, biraz cesaret\n" +
                "Bu bizde var elbet, bilmiyoruz mu ki?"))
        sarkiListesi.add(Sarki("Buray - İstersen", R.drawable.istersen_resim, R.raw.istersen_buray, "İzini kaybettiğim duygulara\n" +
                "Bir gülüşle kavuşmakmış aşk\n" +
                "Sana anlatılan her masala\n" +
                "Bile bile aldanmakmış aşk\n" +
                "Ansızın umutsuzluk yelken açıp uzaklaşınca ufuktan\n" +
                "Anlıyorsun bak\n" +
                "Sonbaharda yapraklar sararırken\n" +
                "Sende yeşile bürünür aşk\n" +
                "İstersen yak, savur dağıt beni yarala\n" +
                "Al bütün varım yoğum senindir\n" +
                "Ben yazdım seni, diğer yarıma\n" +
                "İstersen yık, acıt kanat beni parçala\n" +
                "Ölsem de kıyan senin elindir\n" +
                "Sen dokun ziyan, olmaz bana\n" +
                "İzini kaybettiğim duygulara\n" +
                "Bir gülüşle kavuşmakmış aşk\n" +
                "Sana anlatılan her masala\n" +
                "Bile bile aldanmakmış aşk\n" +
                "Ansızın umutsuzluk yelken açıp uzaklaşınca ufuktan\n" +
                "Anlıyorsun bak\n" +
                "Sonbaharda yapraklar sararırken\n" +
                "Sende yeşile bürünür aşk\n" +
                "Dalgaları durulur sular gibi\n" +
                "Hasretin çarpar yüreğime\n" +
                "Saçlarını savurur rüzgar gibi\n" +
                "Ay gibi parlar geceme\n" +
                "İstersen yak, savur dağıt beni yarala\n" +
                "Al bütün varım yoğum senindir\n" +
                "Ben yazdım seni, diğer yarıma\n" +
                "İstersen yık, acıt kanat beni parçala\n" +
                "Ölsem de kıyan senin elindir\n" +
                "Sen dokun ziyan, olmaz bana\n" +
                "Sen iste dağları\n" +
                "Sen iste yolları aşayım\n" +
                "Geç kalma yaz beni, diğer yarına\n" +
                "Sen iste dağları\n" +
                "Sen iste yolları aşayım, of\n" +
                "Sen dokun ziyan olmaz bana\n" +
                "Sen iste dağları\n" +
                "Sen iste yolları aşayım\n" +
                "Geç kalma yaz beni, diğer yarına\n" +
                "Sen iste dağları\n" +
                "Sen iste yolları aşayım, of\n" +
                "Sen dokun ziyan olmaz bana"))
        sarkiListesi.add(Sarki("Gökçe - Ne Yapardım", R.drawable.ne_yapardim_resim, R.raw.ne_yapardim_gokce, "Kendi başına buyruk\n" +
                "Herkes peşimde kuyruk\n" +
                "Parmağımın ucuna doladığım\n" +
                "Herkesin ahını almışım ki\n" +
                "Bana bakışına kul köle\n" +
                "Her cümlem ezberimde\n" +
                "Ne yediğini, içtiğini bilmesem\n" +
                "N′apardım bilmem\n" +
                "N'apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N′apardım bilmem\n" +
                "N'apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N'apardım bilmem\n" +
                "Ben eserdim yel gibi\n" +
                "Gürler giderdim şimşek gibi\n" +
                "Kafam atar aramazdım\n" +
                "Canım ister, kıramazdı etraftaki kimse beni\n" +
                "Şimdi dizinin dibinde\n" +
                "İplerim senin elinde\n" +
                "Üşümüş kedi yavrusu gibi sensiz\n" +
                "N′apardım bilmem\n" +
                "N′apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N'apardım bilmem\n" +
                "N′apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N'apardım bilmem\n" +
                "Bu nasıl bir aşk?\n" +
                "Söyle neden bu yaş?\n" +
                "Hadi gel ne olur, yine olalım\n" +
                "Bitmesin bu deli aşk\n" +
                "N′apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N'apardım bilmem\n" +
                "N′apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N'apardım bilmem\n" +
                "N'apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N′apardım bilmem\n" +
                "N′apardım bilmem\n" +
                "Seni bir gün görmesem\n" +
                "Sesini bile duymasam\n" +
                "N'apardım bilmem\n" +
                "N′apardım bilmem\n" +
                "N'apardım..."))
        sarkiListesi.add(Sarki("Murat Dalkılıç - İki Yol", R.drawable.iki_yol_resim, R.raw.iki_yol_murat_dalkilic, "Tek bir soru özledin mi\n" +
                "Tamam mısın bensiz de\n" +
                "Hem ağır hem gidiyor gücüme\n" +
                "Gerçeği duymak zor\n" +
                "Korkmasaydın yepyeni sayfalar açardık\n" +
                "Şu an yanımda olsan\n" +
                "Aşktan bu adayı yakardık\n" +
                "Hep aynı konu güven sorunu\n" +
                "Bi' beceremedin gitti onu\n" +
                "İki yol düşünce bir sana bir bana\n" +
                "Apayrı hayatlara\n" +
                "Deli mi dedin alası burda\n" +
                "Artık akıl arama topla beni sokaktan\n" +
                "Söyleriz arkandan acılı acılı şarkılar rakıyla\n" +
                "Neyi koyabilirim ki yerine\n" +
                "Battım dibine olmasın kurtaran\n" +
                "Olmasın kurtaran\n" +
                "Tek bir soru özledin mi\n" +
                "Tamam mısın bensiz de\n" +
                "Hem ağır hem gidiyor gücüme\n" +
                "Gerçeği duymak zor\n" +
                "Korkmasaydın yepyeni sayfalar açardık\n" +
                "Şu an yanımda olsan\n" +
                "Aşktan bu adayı yakardık\n" +
                "Hep aynı konu güven sorunu\n" +
                "Bi' beceremedin gitti onu\n" +
                "İki yol düşünce bir sana bir bana\n" +
                "Apayrı hayatlara\n" +
                "Deli mi dedin alası burda\n" +
                "Artık akıl arama topla beni sokaktan\n" +
                "Söyleriz arkandan acılı acılı şarkılar rakıyla\n" +
                "Neyi koyabilirim ki yerine\n" +
                "Battım dibine olmasın kurtaran\n" +
                "Olmasın kurtaran\n" +
                "Hep aynı konu güven sorunu\n" +
                "Bi' beceremedin gitti onu\n" +
                "İki yol düşünce bir sana bir bana\n" +
                "Apayrı hayatlara\n" +
                "Deli mi dedin alası burda\n" +
                "Artık akıl arama topla beni sokaktan\n" +
                "Söyleriz arkandan acılı acılı şarkılar rakıyla\n" +
                "Neyi koyabilirim ki yerine\n" +
                "Battım dibine olmasın kurtaran\n" +
                "Olmasın kurtaran"))
        sarkiListesi.add(Sarki("DKTT - Yapma N'olursun", R.drawable.yapma_nolursun_resim, R.raw.yapma_nolursun_dktt_akustik, "Ananas gibi, ahududu gibi, ama daha çok avokado gibi tabi\n" +
                "Bunu ben bilirim, bir de benim gibileri, inan ki, inan ki\n" +
                "Denedim bizi ruhumun ikizi. sandım aynı parmaklarımızın izi\n" +
                "Seni gördüğümde vurdu bir kalp krizi, inan ki, inan ki\n" +
                "Yaramaz kedi, yok ki tabi dili nasıl söyler ki sana olanı biteni?\n" +
                "Yokluğunda kaldım ben bir kemik bir deri, inan ki, inan ki\n" +
                "Zor, çok zor\n" +
                "Yapma n'olursun, bırak o yerimi doldursun\n" +
                "Bana ihtiyacın olursa, sarıl ona elbet unutursun\n" +
                "Yapma n'olursun, bırak o yerimi doldursun\n" +
                "Bana ihtiyacın olursa, sarıl ona elbet unutursun\n" +
                "Dediler seni sordu yine biri, kalbi masmavi denizler gibi\n" +
                "Bunu duyduğumda ben öldüm bir nevi, inan ki, inan ki\n" +
                "Sıcacık teni, kıvrımlı beli nasıl unuturum ki boynundaki o beni?\n" +
                "Bunlar yine başımı döndürmemeli, zor ki, inan ki\n" +
                "Dönemem geri, olmalıyım deli, girmişse kalbine bambaşka biri\n" +
                "Hatırımda gittiğin gün dün gibi, inan ki, inan ki\n" +
                "Zor, çok zor\n" +
                "Yapma n'olursun, bırak o yerimi doldursun\n" +
                "Bana ihtiyacın olursa, sarıl ona elbet unutursun\n" +
                "Yapma n'olursun, bırak o yerimi doldursun\n" +
                "Bana ihtiyacın olursa, sarıl ona elbet unutursun\n" +
                "Yapma n'olursun, bırak o yerimi doldursun\n" +
                "Bana ihtiyacın olursa, sarıl ona elbet unutursun\n" +
                "Yapma n'olursun, bırak o yerimi doldursun\n" +
                "Bana ihtiyacın olursa, sarıl ona elbet unutursun"))
        sarkiListesi.add(Sarki("Melike Şahin - Diva Yorgun", R.drawable.diva_yorgun_resim, R.raw.diva_yorgun_melike_sahin, "Biliyordun bu diva yorgun\n" +
                "Sözü bi’ geçmez gönlüne\n" +
                "Bana geldiğin canım her gün\n" +
                "Ay doğacak ömrüme\n" +
                "Akarından beterinden\n" +
                "Korudu mevlam aklımı\n" +
                "Göğe baktım güneşi gördüm\n" +
                "Talihim döndü mü ne?\n" +
                "Söyle canın tatlı mı\n" +
                "Senin de harbi?\n" +
                "Seven haklı mı?\n" +
                "Böyle içine sığmaz da hani\n" +
                "Elinde kalbin\n" +
                "Kederi saklı mı?\n" +
                "Bilmezdim senden önce bunu\n" +
                "Değmezdi o rüzgarları baharın\n" +
                "Aymazdım ben toy bi’ beşerdim\n" +
                "Öğrendim yüzünde\n" +
                "Kar yağdı şu saçlarıma tut elimi\n" +
                "Varmaz mı menzil bize, bu nedir?\n" +
                "Ben razıyım senden gelene canım\n" +
                "Eğlendim özümde\n" +
                "Gördün mü gözümde?\n" +
                "Kara gözlüm biz seninle\n" +
                "Bir ev kursak yemyeşil\n" +
                "Pervazında bahçesinde\n" +
                "Kumrular mı söyleşir?\n" +
                "Cennet oldun gam telimden\n" +
                "Çal yüreğim iyileşir\n" +
                "Gözlerine baktığımda\n" +
                "Yedi cihan birleşir\n" +
                "Söyle canın tatlı mı\n" +
                "Senin de harbi?\n" +
                "Seven haklı mı?\n" +
                "Böyle içine sığmaz da hani\n" +
                "Elinde kalbin\n" +
                "Kederi saklı mı?\n" +
                "Bilmezdim senden önce bunu\n" +
                "Değmezdi o rüzgarları baharın\n" +
                "Aymazdım ben toy bi’ beşerdim\n" +
                "Öğrendim yüzünde\n" +
                "Kar yağdı şu saçlarıma tut elimi\n" +
                "Varmaz mı menzil bize, bu nedir?\n" +
                "Ben razıyım senden gelene canım\n" +
                "Eğlendim özümde\n" +
                "Bilmezdim senden önce bunu\n" +
                "Değmezdi o rüzgarları baharın\n" +
                "Aymazdım ben toy bi’ beşerdim\n" +
                "Öğrendim yüzünde\n" +
                "Kar yağdı şu saçlarıma tut elimi\n" +
                "Varmaz mı menzil bize, bu nedir?\n" +
                "Ben razıyım senden gelene canım\n" +
                "Eğlendim özümde\n" +
                "Bilmezdim senden önce bunu\n" +
                "Değmezdi o rüzgarları baharın\n" +
                "Aymazdım ben toy bi’ beşerdim\n" +
                "Öğrendim yüzünde\n" +
                "Kar yağdı şu saçlarıma tut elimi\n" +
                "Varmaz mı menzil bize, bu nedir?\n" +
                "Ben razıyım senden gelene canım"))
        sarkiListesi.add(Sarki("Adamlar - Koca Yaşlı Şişko Dünya", R.drawable.koca_yasli_sisko_dunya_resim, R.raw.koca_yasli_sisko_dunya_adamlar, "Yükünü bırak, yamacıma çömel\n" +
                "Üstün başın yara bere, gülüşün özel\n" +
                "Biz bizi iyi biliriz, aynı yolda eskimişiz\n" +
                "Suretimiz benzer\n" +
                "Kiminin babası padişah, sorunu çözer\n" +
                "Kiminin babası fotoğraftan gülümser\n" +
                "Kimi gider uzaya, öbürü bi' odada\n" +
                "Müebbet komada\n" +
                "Her sabah yeni bi' filme başladım\n" +
                "Farklı sonlar istesem de hep aynı finalle bitti\n" +
                "Sonra birden dank etti, dünyayı anladım\n" +
                "Aldım onu karşıma, anlatmaya başladım\n" +
                "Koca yaşlı, şişko dünya\n" +
                "Koca yaşlı, şişko dünya\n" +
                "Ben dağıttım evini, sen erittin beynimi\n" +
                "(Koca yaşlı, şişko dünya)\n" +
                "Gel anlaşalım senle, ver gözümün ferini geri\n" +
                "Geri, geri, geri, geri\n" +
                "Ben dağıttım evini sen erittin beynimi\n" +
                "(Koca yaşlı, şişko dünya)\n" +
                "Gel anlaşalım senle, ver gözümün ferini geri\n" +
                "Açtım bazen ağzımı, çöp kutusu kapağı\n" +
                "Sevdim, kızdım, delirdim, dikkatsizler piriydim\n" +
                "Işıkları kapadım, sabaha geri saydım\n" +
                "İnceden aydım\n" +
                "İpte laf cambazları, cebinde cımbızları\n" +
                "Ne söylesek varmıyo' doğru adrese\n" +
                "Onunkinden bana ne, 12'den vurmak şart değil\n" +
                "Yeteriz biz bize\n" +
                "Her sabah yeni bi' filme başladım\n" +
                "Farklı sonlar istesem de hep aynı finalle bitti\n" +
                "Sonra birden dank etti, dünyayı anladım\n" +
                "Aldım onu karşıma, anlatmaya başladım\n" +
                "Koca yaşlı, şişko dünya\n" +
                "Koca yaşlı, şişko dünya\n" +
                "Ben dağıttım evini, sen erittin beynimi\n" +
                "(Koca yaşlı, şişko dünya)\n" +
                "Gel anlaşalım senle, ver gözümün ferini geri\n" +
                "Geri, geri, geri, geri\n" +
                "Ben dağıttım evini, sen erittin beynimi\n" +
                "(Koca yaşlı, şişko dünya)\n" +
                "Gel anlaşalım senle, ver gözümün ferini geri\n" +
                "Geri, geri\n" +
                "Ben dağıttım evini sen erittin beynimi\n" +
                "(Koca yaşlı, şişko dünya)\n" +
                "Gel anlaşalım senle, ver gözümün ferini geri"))
        sarkiListesi.add(Sarki("Sezen Aksu - Aşktan Ne Haber", R.drawable.asktan_ne_haber_resim, R.raw.asktan_ne_haber_sezen_aksu, "Aç kalbini ben geldim\n" +
                "Sıkı sıkı tut bırakma\n" +
                "Zar zor yıktım duvarlarımı\n" +
                "Kıymetini bil uzatma\n" +
                "Bak yaldızlarımı döktüm\n" +
                "Açtım kapılarımı gir içeri\n" +
                "Gör parklarımı bahçelerimi\n" +
                "Anla ben büyük harflerden ürktüm\n" +
                "Ben anlamam toptan tüfekten\n" +
                "Ben anlamam taştan yürekten\n" +
                "Anlamam akıntıya kürekten\n" +
                "Bunları boşver ne haber aşktan\n" +
                "Ben anlamam toptan tüfekten\n" +
                "Ben anlamam taştan yürekten\n" +
                "Anlamam akıntıya kürekten\n" +
                "Bunları boşver ne haber aşktan\n" +
                "\n" +
                "Gözlerinin arkasını\n" +
                "Sözlerinin altyazısını\n" +
                "Kalp diline çevirdim çoktan\n" +
                "Okudum öztürkçe acısını\n" +
                "Bak yaldızlarımı döktüm\n" +
                "Açtım kapılarımı gir içeri\n" +
                "Gör parklarımı bahçelerimi\n" +
                "Anla ben büyük harflerden ürktüm\n" +
                "\n" +
                "Ben anlamam toptan tüfekten\n" +
                "Ben anlamam taştan yürekten\n" +
                "Anlamam akıntıya kürekten\n" +
                "Bunları boşver ne haber aşktan\n" +
                "Ben anlamam toptan tüfekten\n" +
                "Ben anlamam taştan yürekten\n" +
                "Anlamam akıntıya kürekten\n" +
                "Bunları boşver ne haber aşktan\n" +
                "\n" +
                "(Ben anlamam)\n" +
                "(Ben anlamam)\n" +
                "(Bunları boşver ne haber aşktan)"))
        sarkiListesi.add(Sarki("Kenan Doğulu - Rütbeni Bilicen", R.drawable.rutbeni_bilicen_resim, R.raw.rutbeni_bilicen_kenan_dogulu, "Sen bu yollara yeni girmek isterken\n" +
                "Biz geri dönüyorduk\n" +
                "Mütevazı ol, biraz eksiltip söyle\n" +
                "En muhteşem sen olamazsın\n" +
                "\n" +
                "Küçük dağları sen yarattın\n" +
                "Sanki insanlığı sen kurtardın\n" +
                "Kahramansan hani neredesin?\n" +
                "\n" +
                "\"Neydim\" demeyip \"ne oldum\"cular\n" +
                "Hep tepetaklak savruldular\n" +
                "Nankörlük hain huy, yandılar\n" +
                "\n" +
                "Ustan \"eyvah\" diyecek\n" +
                "Rüzgâr çok sert esecek\n" +
                "İyilikten vazgeçecek\n" +
                "Acı biberi diline kaşık ile sürecek\n" +
                "\n" +
                "Sen hep kendini bilice'n\n" +
                "Geçme sınırını çizice'n\n" +
                "Önce rütbeni bilice'n\n" +
                "(Bilice'n, rütbeni bilice'n)\n" +
                "\n" +
                "Herkes kendini bilecek\n" +
                "Durma sınırını çizecek\n" +
                "Kendi restini çekecek\n" +
                "\n" +
                "Bu âlemde kendini bilice'n\n" +
                "Geçme sınırını çizice'n\n" +
                "Önce rütbeni bilice'n\n" +
                "(Bilice'n, rütbeni bilice'n)\n" +
                "\n" +
                "Artık herkes kendini bilecek\n" +
                "Durma sınırını çizecek\n" +
                "Kendi restini çekecek\n" +
                "\n" +
                "Hak ararken yine haddini aştın\n" +
                "Bu cesaret bardaktan taştı\n" +
                "Saygılı ol, biraz çamursuz güreş\n" +
                "Emeğe saygı bu kadar mı?\n" +
                "\n" +
                "Küçük dağları sen yarattın\n" +
                "Sanki insanlığı sen kurtardın\n" +
                "Kahramansan hani neredesin?\n" +
                "\n" +
                "\"Neydim\" demeyip \"ne oldum\"cular\n" +
                "Hep tepetaklak savruldular\n" +
                "Nankörlük hain huy, yandılar\n" +
                "\n" +
                "Ustan \"eyvah\" diyecek\n" +
                "Rüzgâr çok sert esecek\n" +
                "İyilikten vazgeçecek\n" +
                "Acı biberi diline kaşık ile sürecek\n" +
                "\n" +
                "Sen hep kendini bilice'n\n" +
                "Geçme sınırını çizice'n\n" +
                "Önce rütbeni bilice'n\n" +
                "\n" +
                "Herkes kendini bilecek\n" +
                "Durma sınırını çizecek\n" +
                "Kendi restini çekecek\n" +
                "\n" +
                "Bu âlemde kendini bilice'n\n" +
                "Geçme sınırını çizice'n\n" +
                "Önce rütbeni bilice'n\n" +
                "(Bilice'n, rütbeni bilice'n)\n" +
                "\n" +
                "Artık herkes kendini bilecek\n" +
                "Durma sınırını çizecek\n" +
                "Kendi restini çekecek\n" +
                "(Restini çekecek)\n" +
                "\n" +
                "Sen hep kendini bilice'n\n" +
                "Geçme sınırını çizice'n\n" +
                "Önce rütbeni bilice'n\n" +
                "(Rütbeni bilice'n)\n" +
                "\n" +
                "Herkes kendini bilecek\n" +
                "Durma sınırını çizecek\n" +
                "Kendi restini çekecek\n" +
                "\n" +
                "Bu âlemde kendini bilice'n\n" +
                "Geçme sınırını çizice'n\n" +
                "Önce rütbeni bilice'n\n" +
                "(Bilice'n, rütbeni bilice'n)\n" +
                "\n" +
                "Artık herkes kendini bilecek\n" +
                "Durma sınırını çizecek\n" +
                "Kendi restini çekecek\n" +
                "\n" +
                "Eyvallah..."))
    }
    "huzunlu" -> {
        sarkiListesi.add(Sarki("Gökhan Özen - Korkak", R.drawable.korkak_resim, R.raw.korkak_gokhan_ozen, "Kızgınlıklar geçer belki zamanla\n" +
                "Kırgınlığım asla\n" +
                "Olduğu kadar olmadığı kader\n" +
                "Deyipte gidelim mi şimdi\n" +
                "Kızgınlıklar geçer belki zamanla\n" +
                "Kırgınlığım asla\n" +
                "Olduğu kadar olmadığı kader\n" +
                "Deyipte gidelim mi şimdi\n" +
                "İkimizden geriye bak\n" +
                "Bir oyun bir oyuncak\n" +
                "Biri çok seven biri korkak\n" +
                "Korkak başım omuzlarına ağır gelmiş ya\n" +
                "Bırak bana büyük aşkını anlatma\n" +
                "Ne var senin oyuncağın kırıldıysa\n" +
                "Benim kalbim paramparça\n" +
                "Korkak başım omuzlarına ağır gelmiş ya\n" +
                "Bırak bana büyük acını anlatma\n" +
                "Ne var senin oyuncağın kırıldıysa\n" +
                "Benim kalbim paramparça\n" +
                "İkimizden geriye bak\n" +
                "Bir oyun bir oyuncak\n" +
                "Biri çok seven biri korkak\n" +
                "Korkak başım omuzlarına ağır gelmiş ya\n" +
                "Bırak bana büyük aşkını anlatma\n" +
                "Ne var senin oyuncağın kırıldıysa\n" +
                "Benim kalbim paramparça\n" +
                "Korkak başım omuzlarına ağır gelmiş ya\n" +
                "Bırak bana büyük acını anlatma\n" +
                "Ne var senin oyuncağın kırıldıysa\n" +
                "Benim kalbim paramparça\n" +
                "Korkak\n" +
                "Ne var senin oyuncağın kırıldıysa\n" +
                "Benim kalbim..."))
        sarkiListesi.add(Sarki("Seksendört - Bir Aşk", R.drawable.bir_ask_resim, R.raw.bir_ask_seksendort, "Sağımda, solumda, sensizliğim var\n" +
                "Sensiz olmuyor, alışkanlığım var\n" +
                "Önümde, sonumda, hep ayrılık var\n" +
                "Yalnız olmuyor, pişmanlığım var\n" +
                "Sönmüş gecenin külü üstüme\n" +
                "Ben yaşarım gecelerde\n" +
                "Gündüz güneşi yakar içimi\n" +
                "Ben yanmışım senelerce\n" +
                "Nasıl olsa, bitecekti\n" +
                "Or'da bir aşk yeni bitiyor\n" +
                "Biri gidiyor, kaçıyormuş gibi\n" +
                "Dibe batıyor, içe çöküyor\n" +
                "Üzerime kumu atıyor\n" +
                "Alev alıyor, bugün olmuş gibi\n" +
                "Yine acıyor, sinir ediyor\n" +
                "Sonra biri çıkageliyor\n" +
                "Onu seviyor\n" +
                "Olur olmaz yere yine acıyor\n" +
                "Sinir ediyor\n" +
                "Kaderine boyun eğiyor\n" +
                "Yine gidiyor\n" +
                "Tek bildiği şeyi yine yapıyor\n" +
                "Kaçıyor\n" +
                "Sağımda, solumda, sensizliğim var\n" +
                "Sensiz olmuyor, alışkanlığım var\n" +
                "Önümde, sonumda, hep ayrılık var\n" +
                "Yalnız olmuyor, pişmanlığım var\n" +
                "Sönmüş gecenin külü üstüme\n" +
                "Ben yaşarım gecelerde\n" +
                "Gündüz güneşi yakar içimi\n" +
                "Ben yanmışım senelerce\n" +
                "Nasıl olsa, bitecekti\n" +
                "Or'da bir aşk yeni bitiyor\n" +
                "Biri gidiyor, kaçıyormuş gibi\n" +
                "Dibe batıyor, içe çöküyor\n" +
                "Üzerime kumu atıyor\n" +
                "Alev alıyor, bugün olmuş gibi\n" +
                "Yine acıyor, sinir ediyor\n" +
                "Sonra biri çıkageliyor\n" +
                "Onu seviyor\n" +
                "Olur olmaz yere yine acıyor\n" +
                "Sinir ediyor\n" +
                "Kaderine boyun eğiyor\n" +
                "Yine gidiyor\n" +
                "Tek bildiği şeyi yine yapıyor\n" +
                "Kaçıyor\n" +
                "Or'da bir aşk yeni bitiyor\n" +
                "Biri gidiyor, kaçıyormuş gibi\n" +
                "Dibe batıyor, içe çöküyor\n" +
                "Üzerime kumu atıyor\n" +
                "Alev alıyor, bugün olmuş gibi\n" +
                "Yine acıyor, sinir ediyor\n" +
                "Sonra biri çıkageliyor\n" +
                "Onu seviyor\n" +
                "Olur olmaz yere yine acıyor\n" +
                "Sinir ediyor\n" +
                "Kaderine boyun eğiyor\n" +
                "Yine gidiyor\n" +
                "Tek bildiği şeyi yine yapıyor\n" +
                "Kaçıyor"))
        sarkiListesi.add(Sarki("Kolpa - Gurur Benim Neyime", R.drawable.gurur_benim_neyime_resim, R.raw.gurur_benim_neyime_kolpa, "Kaldı yine ismin dilimin ucunda\n" +
                "Sonradan gelir hep aklım başıma\n" +
                "Baktım kaldım gözlerinin içine\n" +
                "Kaçırdın gözlerini bıraktın ellerini\n" +
                "Sana ne şiirler ne şarkılar yazdım ama\n" +
                "Diyemedim gitme diye\n" +
                "Olmadı yapamadım adam gibi unutamadım\n" +
                "Diyemedim bitti diye\n" +
                "Gel desen gelirim hadi git de ben giderim\n" +
                "Sevmesen de severim gurur benim neyime\n" +
                "Kim ne derse desin söz geçmiyor ki dilime\n" +
                "Kapanırım dizlerine gurur benim neyime\n" +
                "Gel desen gelirim hadi git de ben giderim\n" +
                "Sevmesen de severim gurur benim neyime\n" +
                "Kim ne derse desin söz geçmiyor ki dilime\n" +
                "Kapanırım dizlerine gurur benim neyime\n" +
                "Kaldı yine ismin dilimin ucunda\n" +
                "Sonradan gelir hep aklım başıma\n" +
                "Baktım kaldım gözlerinin içine\n" +
                "Kaçırdın gözlerini bıraktın ellerini\n" +
                "Sana ne şiirler ne şarkılar yazdım ama\n" +
                "Diyemedim gitme diye\n" +
                "Olmadı yapamadım adam gibi unutamadım\n" +
                "Diyemedim bitti diye\n" +
                "Gel desen gelirim hadi git de ben giderim\n" +
                "Sevmesen de severim gurur benim neyime\n" +
                "Kim ne derse desin söz geçmiyor ki dilime\n" +
                "Kapanırım dizlerine gurur benim neyime\n" +
                "Gel desen gelirim hadi git de ben giderim\n" +
                "Sevmesen de severim gurur benim neyime\n" +
                "Kim ne derse desin söz geçmiyor ki dilime\n" +
                "Kapanırım dizlerine gurur benim neyime"))
        sarkiListesi.add(Sarki("Blok3 - Sevmeyi Denemedin", R.drawable.sevmeyi_denemedin_resim, R.raw.sevmeyi_denemedin_blok3, "Gittim, baş edemedim, kaldım, geçinemedik\n" +
                "Beni sevmeyi hiç denemedin, yalan değil\n" +
                "Lanet olsun kalbime, bi' türlü bitiremedim\n" +
                "Hayaline âşık oldum ben, sana değil\n" +
                "Gittim, baş edemedim, kaldım, geçinemedik\n" +
                "Beni sevmeyi hiç denemedin, yalan değil\n" +
                "Lanet olsun kalbime, bi' türlü bitiremedim\n" +
                "Hayaline âşık oldum ben, sana değil (yalan değil)\n" +
                "Sana baktığımda zaman kısa sürerdi\n" +
                "Bütün yıldızlar hep senin için kayardı\n" +
                "Seni bulmam için fısıldaman yeterdi\n" +
                "Ner'de olursan ol, ben sesini duyardım\n" +
                "Uyardım, seni çok uyardım, of\n" +
                "Uyardım, seni çok uyardım, of\n" +
                "Yalan mı, her şey mi yalanmış? Of\n" +
                "Ben mağdur olandım, of\n" +
                "Gittim, baş edemedim, kaldım, geçinemedik\n" +
                "Beni sevmeyi hiç denemedin, yalan değil\n" +
                "Lanet olsun kalbime, bi' türlü bitiremedim\n" +
                "Hayaline âşık oldum ben, sana değil\n" +
                "Gittim, baş edemedim, kaldım, geçinemedik\n" +
                "Beni sevmeyi hiç denemedin, yalan değil\n" +
                "Lanet olsun kalbime, bi' türlü bitiremedim\n" +
                "Hayaline âşık oldum ben, sana değil\n" +
                "Gittim, baş edemedim\n" +
                "Beni sevmeyi hiç denemedin\n" +
                "Lanet olsun kalbime\n" +
                "Hayaline âşık oldum ben, sana değil"))
        sarkiListesi.add(Sarki("Yüzyüzeyken Konuşuruz - Son Seslenişim", R.drawable.son_seslenisim_resim, R.raw.son_seslenisim_yuzyuzeyken_konusuruz, "Bir bilsen ne hâllerdeyim\n" +
                "Öldüm de gömülmelerdeyim\n" +
                "Depremsiz başıma yıkıldı evim\n" +
                "Bak, taksi kapıda bekliyor\n" +
                "Ki'tlendi, ayağım gitmiyor\n" +
                "Al, kalbim neyine yetmiyor?\n" +
                "Bir bilsen ne hâllerdeyim\n" +
                "Öldüm de gömülmelerdeyim\n" +
                "Depremsiz başıma yıkıldı evim\n" +
                "Bak, taksi kapıda bekliyor\n" +
                "Ki'tlendi, ayağım gitmiyor\n" +
                "Al, kalbim neyine yetmiyor?\n" +
                "Bu sana son seslenişim\n" +
                "Bunca yıl beklemişim\n" +
                "Bundandır vazgeçişim\n" +
                "Bu sana son seslenişim\n" +
                "Bunca yıl beklemişim\n" +
                "Bundandır vazgeçişim\n" +
                "Bak, gölgen yansıyor dağlara\n" +
                "İnancım kalmadı güllere\n" +
                "Ben ner'den başlasam ölmeye?\n" +
                "İlk gençlik mutlu bir hatıra\n" +
                "Bir şehri ilk kez görür gibi\n" +
                "Sakli'cak bir mezar var mı beni?\n" +
                "Bu sana son seslenişim\n" +
                "Bunca yıl beklemişim\n" +
                "Bundandır vazgeçişim\n" +
                "Bu sana son seslenişim\n" +
                "Bunca yıl beklemişim\n" +
                "Bundandır vazgeçişim"))
        sarkiListesi.add(Sarki("Blok3 - Kusura Bakma", R.drawable.kusura_bakma_resim, R.raw.kusura_bakma_blok3, "Senden geçemiyorum ben hâlâ\n" +
                "Kusura bakma, özledim ama söyleyemiyorum\n" +
                "Her detayın aklımda, unutmam asla\n" +
                "Çok içtim, önümü göremiyorum\n" +
                "Senden geçemiyorum ben hâlâ\n" +
                "Kusura bakma, özledim ama söyleyemiyorum\n" +
                "Her detayın aklımda, unutmam asla\n" +
                "Çok içtim, önümü göremiyorum\n" +
                "Bizde aynı her şey öyle bıraktığın gibi\n" +
                "Evet, hâlâ düzeltmedim uyku düzenimi\n" +
                "Ne arayan var ne soran var senden sonra beni\n" +
                "Galiba bilememişim senin kıymetini\n" +
                "Ama Allah var seni çok özledim\n" +
                "Daha dur, anlatma, doluyo' gözlerim\n" +
                "Yanamam, yok, yanamam, yok\n" +
                "Sensiz beni bende sevmedim\n" +
                "Senden geçemiyorum ben hâlâ\n" +
                "Kusura bakma, özledim ama söyleyemiyorum\n" +
                "Her detayın aklımda, unutmam asla\n" +
                "Çok içtim, önümü göremiyorum\n" +
                "Senden geçemiyorum ben hâlâ\n" +
                "Kusura bakma, özledim ama söyleyemiyorum\n" +
                "Her detayın aklımda, unutmam asla\n" +
                "Çok içtim, önümü göremiyorum"))
        sarkiListesi.add(Sarki("Ebru Gündeş - Söyleyin", R.drawable.soyleyin_resim, R.raw.soyleyin_ebru_gundes, "Bu aralar, çok yorgunum\n" +
                "Hep isyanka, hep mutsuzum\n" +
                "Alnımda ki kara yazı\n" +
                "Ecel gibi, silinmiyor\n" +
                "İçimde ki kurşun değil\n" +
                "Aşk yarası, kapanmıyor\n" +
                "Söyleyin bi daha anmasın benim adımı\n" +
                "Söyleyin daha unutmadım yalanlarını\n" +
                "Söyleyin mahşere sakladım günahlarını\n" +
                "Söyleyin bilsin, söyleyin bilsin\n" +
                "Söyleyin bi daha anmasın benim adımı\n" +
                "Söyleyin daha unutmadım yalanlarını\n" +
                "Söyleyin mahşere sakladım günahlarını\n" +
                "Söyleyin bilsin, söyleyin bilsin\n" +
                "Bu aralar, çok yorgunum\n" +
                "Hep isyankar, hep mutsuzum\n" +
                "Alnımda ki kara yazı\n" +
                "Ecel gibi, silinmiyor\n" +
                "İçimde ki kurşun değil\n" +
                "Aşk yarası, kapanmıyor\n" +
                "Söyleyin bi daha anmasın benim adımı\n" +
                "Söyleyin daha unutmadım yalanlarını\n" +
                "Söyleyin mahşere sakladım günahlarını\n" +
                "Söyleyin bilsin, söyleyin bilsin\n" +
                "Söyleyin bi daha anmasın benim adımı\n" +
                "Söyleyin daha unutmadım yalanlarını\n" +
                "Söyleyin mahşere sakladım günahlarını\n" +
                "Söyleyin bilsin, söyleyin bilsin"))
        sarkiListesi.add(Sarki("Demet Akalın - Yekten", R.drawable.yekten_resim, R.raw.yekten_demet_akalin, "Issız bir adada tek başına\n" +
                "Kalmak gibi seninle birlikte olmak\n" +
                "Bi' yolun sonuna çok inanıp da\n" +
                "Yolda kalmak gibi seninle solmak\n" +
                "\n" +
                "Adını bile unutsam keşke\n" +
                "Tüm anılarım senle bitse\n" +
                "\n" +
                "Beni bana yekten kırdıran hayatın\n" +
                "Nedenini bilsem ne fark eder ki?\n" +
                "Oluruna bir sen bir ben inanırım\n" +
                "Yeni yola dönsem ne fark eder ki?\n" +
                "\n" +
                "Beni bana yekten kırdıran hayatın\n" +
                "Nedenini bilsem ne fark eder ki?\n" +
                "Oluruna bir sen bir ben inanırım\n" +
                "Yeni yola dönsem ne fark eder ki?\n" +
                "\n" +
                "Bana iyi gelecek mi\n" +
                "Bilsem neden gittiğini?\n" +
                "İçim soğur mu dersin\n" +
                "Haber alsam başkasını sevdiğini?\n" +
                "\n" +
                "Beni bana yekten kırdıran hayatın\n" +
                "Nedenini bilsem ne fark eder ki?\n" +
                "Oluruna bir sen bir ben inanırım\n" +
                "Yeni yola dönsem ne fark eder ki?\n" +
                "\n" +
                "Beni bana yekten kırdıran hayatın\n" +
                "Nedenini bilsem ne fark eder ki?\n" +
                "Oluruna bir sen bir ben inanırım\n" +
                "Yeni yola dönsem ne fark eder ki?\n" +
                "\n" +
                "Beni bana yekten kırdıran hayatın\n" +
                "Nedenini bilsem ne fark eder ki?\n" +
                "Oluruna bir sen bir ben inanırım\n" +
                "Yeni yola dönsem ne fark eder ki?\n" +
                "Ne değişir ki?"))
        sarkiListesi.add(Sarki("Ebru Gündeş - Yüreğimden Tut", R.drawable.yuregimden_tut_resim, R.raw.yuregimden_tut_ebru_gundes, "Sevdan kuşlar misali\n" +
                "Gelip kalbime kondu\n" +
                "Ömrüm kışlar gibiydi\n" +
                "Sonsuz bir bahar oldu\n" +
                "Esmer bir akşam vakti\n" +
                "Senle yeniden doğdum\n" +
                "Benden çaldıkları, \"Unut\" dedikleri\n" +
                "Kaybettiğim kaderi buldum\n" +
                "Dünyanın yükünü yazsalar payıma\n" +
                "Dost düşman bir olup çıksa da yoluma\n" +
                "Vazgeçmem senden yine de\n" +
                "Ben aşkla yürürüm ateşe\n" +
                "Yeter ki sen ellerimden tut\n" +
                "Dünyanın yükünü yazsalar payıma\n" +
                "Dost düşman bir olup çıksa da yoluma\n" +
                "Vazgeçmem senden yine de\n" +
                "Ben aşkla yürürüm ateşe\n" +
                "Yeter ki sen ellerimden tut\n" +
                "Herkes günaha batmış\n" +
                "Sorsan adı hayatmış\n" +
                "Hâlâ yalansız, masum\n" +
                "Bir tek gözlerin kalmış\n" +
                "Esmer bir akşam vakti\n" +
                "Senle yeniden doğdum\n" +
                "Benden çaldıkları, \"Unut\" dedikler\n" +
                "Kaybettiğim kaderi buldum\n" +
                "Dünyanın yükünü yazsalar payıma\n" +
                "Dost düşman bir olup çıksa da yoluma\n" +
                "Vazgeçmem senden yine de\n" +
                "Ben aşkla yürürüm ateşe\n" +
                "Yeter ki sen ellerimden tut\n" +
                "Dünyanın yükünü yazsalar payıma\n" +
                "Dost düşman bir olup çıksa da yoluma\n" +
                "Vazgeçmem senden yine de\n" +
                "Ben aşkla yürürüm ateşe\n" +
                "Yeter ki sen ellerimden tut"))
        sarkiListesi.add(Sarki("Blok3 - Zehirli Gül", R.drawable.zehirli_gul_resim, R.raw.zehirli_gul_blok3, "Yine düşüyorum en dibe\n" +
                "Yine düşüyorum en dibe\n" +
                "Kendime geleyim, ah\n" +
                "Yine düşüyorum en dibe, beni bi' bırak, kendime geleyim\n" +
                "Söz geçiremem kendime, biliyo'sun, senin tek lafına köleyim\n" +
                "Beni biraz anlasan ya da hiç anlama, ben kaç defa denedim\n" +
                "Düşüyorum en dibe, beni bi' bırak, kendime geleyim\n" +
                "Yine düşüyorum en dibe, beni bi' bırak, kendime geleyim\n" +
                "Söz geçiremem kendime, biliyo'sun, senin tek lafına köleyim\n" +
                "Beni biraz anlasan ya da hiç anlama, ben kaç defa denedim\n" +
                "Düşüyorum en dibe, beni bi' bırak, kendime geleyim\n" +
                "Sen bi' savaşsın, evet ve ben hiç kavgadan kaçmadım\n" +
                "Aslına bakarsan bunlar benim en güzel yaşlarım\n" +
                "Dört gün olmuş bugün, ben hâlâ hiçbi' şey yememişim\n" +
                "Zorla yemek yedirdiler bugün arkadaşlarım (ah, neden?)\n" +
                "Kaybettim, bak, akıl sağlığımı (ah)\n" +
                "Kaybettim ellerimden benim sandığımı\n" +
                "Bana, \"Hasta\" diyip duruyo'du, haklıymışsın, evet\n" +
                "Şimdi hatırlattın bana kime şiir yazdığımı (ah)\n" +
                "Her gece kurup durdum, niye, oğlum, niye?\n" +
                "Her yolu denedim o güzel yüzün gülsün diye\n" +
                "Tehlike hissedersen her zaman önünde yürürüm\n" +
                "Çünkü eğer bi' şey olursa da bana olsun diye\n" +
                "Mutlu zannettiniz kolpadan gülenleri\n" +
                "Kalan haklı, kimse sormuyo' gidenleri\n" +
                "Zehirli bi' güle ben âşık oldum\n" +
                "Bana acımadı, öldürdü dikenleri\n" +
                "Yine düşüyorum en dibe, beni bi' bırak, kendime geleyim\n" +
                "Söz geçiremem kendime, biliyo'sun, senin tek lafına köleyim\n" +
                "Beni biraz anlasan ya da hiç anlama, ben kaç defa denedim\n" +
                "Düşüyorum en dibe, beni bi' bırak, kendime geleyim\n" +
                "Yine düşüyorum en dibe, beni bi' bırak, kendime geleyim\n" +
                "Söz geçiremem kendime, biliyo'sun, senin tek lafına köleyim\n" +
                "Beni biraz anlasan ya da hiç anlama, ben kaç defa denedim\n" +
                "Düşüyorum en dibe, beni bi' bırak, kendime geleyim"))
    }
    "sakin" -> {
        sarkiListesi.add(Sarki("Doğa - Yağmur Sesi", R.drawable.yagmur_resim, R.raw.rahatlatici_fon_sakin, "(Yağmurun huzur veren sesi...)"))
        sarkiListesi.add(Sarki("Enstrümantal - Piyano Keman", R.drawable.piyano_resim, R.raw.piyano_keman, "(Enstrümantal müzik keyfi...)"))
    }
    "odak" -> {
        sarkiListesi.add(Sarki("Evgeny Grinko - Valse", R.drawable.valse1_resim, R.raw.valse_evgeny_grinko, "..."))
        sarkiListesi.add(Sarki("Nur Güleç - Teselli", R.drawable.teselli1_resim, R.raw.teselli_nur_gulec_odak, "..."))
        sarkiListesi.add(Sarki("Yann Tiersen - Comptine", R.drawable.comptine_resim, R.raw.comptine_dun, "..."))
    }
    "enerji" -> {
        sarkiListesi.add(Sarki("Serdar Ortaç - Heyecan", R.drawable.heyecan_resim, R.raw.heyecan_serdar_ortac, "Bulamam dedim bulamadım (bulamadım)\n" +
                "Yıllar önce rastladım aşka\n" +
                "Muhtelif yerlerden yürütüp\n" +
                "Canım çekti gördüğüm anda\n" +
                "O da tesadüf\n" +
                "Bilir miydim ayrılacağımı\n" +
                "Hüzün kadar sarsılacağımı\n" +
                "Daldan dala savrulacağımı\n" +
                "O da tesadüf\n" +
                "Deliler gibi yanıyorum (yanıyorum)\n" +
                "Yuvadan uçup gidiyorum (gidiyorum)\n" +
                "Yaşım özneden büyük ama seni\n" +
                "Adım adım, sayıp seviyorum (seviyorum)\n" +
                "Heyecandan ismini bile (ismini bile)\n" +
                "Kazıdım bitik yüreğime (yüreğime)\n" +
                "Senin aşk diyen o diline bile\n" +
                "Doyamadım telaşlanıyorum\n" +
                "Heyecandan her gece hayalini\n" +
                "Unutursam ağlama unut beni\n" +
                "Bebeğim hayatta yok senin gibi\n" +
                "Bulamam dedim bulamadım\n" +
                "Aradım seni çıkıp sokaklara\n" +
                "İsyanım sana değil tüm aşklara\n" +
                "Geceden içip içip sabahlara\n" +
                "Çıkamam dedim çıkamadım (bulamadım)\n" +
                "Yıllar önce rastladım aşka\n" +
                "Muhtelif yerlerden yürütüp\n" +
                "Canım çekti gördüğüm anda\n" +
                "O da tesadüf\n" +
                "Bilir miydim ayrılacağımı\n" +
                "Hüzün kadar sarsılacağımı\n" +
                "Daldan dala savrulacağımı\n" +
                "O da tesadüf\n" +
                "Deliler gibi yanıyorum (yanıyorum)\n" +
                "Yuvadan uçup gidiyorum (gidiyorum)\n" +
                "Yaşım özneden büyük ama seni\n" +
                "Adım adım, sayıp seviyorum (seviyorum)\n" +
                "Heyecandan ismini bile (ismini bile)\n" +
                "Kazıdım bitik yüreğime (yüreğime)\n" +
                "Senin aşk diyen o diline bile\n" +
                "Doyamadım telaşlanıyorum\n" +
                "Heyecandan her gece hayalini\n" +
                "Unutursam ağlama unut beni\n" +
                "Bebeğim hayatta yok senin gibi\n" +
                "Bulamam dedim bulamadım\n" +
                "Aradım seni çıkıp sokaklara\n" +
                "İsyanım sana değil tüm aşklara\n" +
                "Geceden içip içip sabahlara\n" +
                "Çıkamam dedim çıkamadım\n" +
                "(Bulamam dedim bulamadım)\n" +
                "Deliler gibi yanıyorum\n" +
                "Yuvadan uçup gidiyorum\n" +
                "Yaşım özneden büyük ama seni\n" +
                "Adım adım, sayıp seviyorum\n" +
                "Heyecandan her gece hayalini\n" +
                "Unutursam ağlama unut beni\n" +
                "Bebeğim hayatta yok senin gibi\n" +
                "Bulamam dedim bulamadım\n" +
                "Aradım seni çıkıp sokaklara\n" +
                "İsyanım sana değil tüm aşklara\n" +
                "Geceden içip içip sabahlara\n" +
                "Çıkamam dedim çıkamadım\n" +
                "(Bulamam dedim bulamadım)"))
        sarkiListesi.add(Sarki("Gülşen - Be Adam", R.drawable.be_adam_resim, R.raw.be_adam_gulsen, "Gizleme benden çekinme söyle\n" +
                "Yollarıma çık yürekli ol\n" +
                "Saklanma benden derdini söyle\n" +
                "Sen karşıma çık yürekli ol\n" +
                "Kaçırma gözlerini\n" +
                "Dinle kalp sesini\n" +
                "Söyle seviyorsan yürekli ol\n" +
                "Kaçırma gözlerini\n" +
                "Dinle kalp sesini\n" +
                "Söyle seviyorsan yürekli ol\n" +
                "İçine ata ata ne hâle düştün\n" +
                "Tuta tuta çatlayacaksın be adam\n" +
                "Çekinme hadi hadi söyle de kurtul bundan\n" +
                "Kura kura kurudun be adam\n" +
                "İçine ata ata ne hâle düştün\n" +
                "Tuta tuta çatlayacaksın be adam\n" +
                "Çekinme hadi hadi söyle de kurtul bundan\n" +
                "Kura kura kurudun be adam\n" +
                "Gizleme benden çekinme söyle\n" +
                "Yollarıma çık yürekli ol\n" +
                "Saklanma benden derdini söyle\n" +
                "Sen karşıma çık yürekli ol\n" +
                "Kaçırma gözlerini\n" +
                "Dinle kalp sesini\n" +
                "Söyle seviyorsan yürekli ol\n" +
                "Kaçırma gözlerini\n" +
                "Dinle kalp sesini\n" +
                "Söyle seviyorsan yürekli ol\n" +
                "İçine ata ata ne hâle düştün\n" +
                "Tuta tuta çatlayacaksın be adam\n" +
                "Çekinme hadi hadi söyle de kurtul bundan\n" +
                "Kura kura kurudun be adam\n" +
                "İçine ata ata ne hâle düştün\n" +
                "Tuta tuta çatlayacaksın be adam\n" +
                "Çekinme hadi hadi söyle de kurtul bundan\n" +
                "Kura kura kurudun be adam\n" +
                "İçine ata ata ne hâle düştün\n" +
                "Tuta tuta çatlayacaksın be adam\n" +
                "Çekinme hadi hadi söyle de kurtul bundan\n" +
                "Kura kura kurudun be adam\n" +
                "İçine ata ata ne hâle düştün\n" +
                "Tuta tuta çatlayacaksın be adam\n" +
                "Çekinme hadi hadi söyle de kurtul bundan\n" +
                "Kura kura kurudun be adam"))
        sarkiListesi.add(Sarki("Demet Akalın - Afedersin", R.drawable.afedersin_resim, R.raw.afedersin_demet_akalin, "Aramızda herşey bitti\n" +
                "Ayrılalım diyen sen değil miydin?\n" +
                "Ben ağlarken utanmadan\n" +
                "Arkanı dönüp giden sen değil miydin?\n" +
                "\n" +
                "Aramızda herşey bitti\n" +
                "Ayrılalım diyen sen değil miydin?\n" +
                "Ben ağlarken utanmadan\n" +
                "Arkanı dönüp giden sen değil miydin?\n" +
                "\n" +
                "Hayırdır ne oldu pişman mısın?\n" +
                "Bir gece ansızın kapımdasın\n" +
                "Gerçekler acıdır anlaman lazım\n" +
                "Benim için artık sen bir yabancısın\n" +
                "\n" +
                "Yüzünü bile görmek istemiyorum\n" +
                "Yoluma çıkmasan iyi edersin\n" +
                "Sözlerim sana ağır mı geldi?\n" +
                "Kalbini mi kırdım? afedersin\n" +
                "\n" +
                "Yüzünü bile görmek istemiyorum\n" +
                "Yoluma çıkmasan iyi edersin\n" +
                "Sözlerim sana ağır mı geldi?\n" +
                "Kalbini mi kırdım? afedersin\n" +
                "\n" +
                "Aramızda herşey bitti\n" +
                "Ayrılalım diyen sen değil miydin?\n" +
                "Ben ağlarken utanmadan\n" +
                "Arkanı dönüp giden sen değil miydin?\n" +
                "\n" +
                "Aramızda herşey bitti\n" +
                "Ayrılalım diyen sen değil miydin?\n" +
                "Ben ağlarken utanmadan\n" +
                "Arkanı dönüp giden sen değil miydin?\n" +
                "\n" +
                "Hayırdır ne oldu pişman mısın?\n" +
                "Bir gece ansızın kapımdasın\n" +
                "Gerçekler acıdır anlaman lazım\n" +
                "Benim için artık sen bir yabancısın\n" +
                "\n" +
                "Yüzünü bile görmek istemiyorum\n" +
                "Yoluma çıkmasan iyi edersin\n" +
                "Sözlerim sana ağır mı geldi?\n" +
                "Kalbini mi kırdım? afedersin\n" +
                "\n" +
                "Yüzünü bile görmek istemiyorum\n" +
                "Yoluma çıkmasan iyi edersin\n" +
                "Sözlerim sana ağır mı geldi?\n" +
                "Kalbini mi kırdım? afedersin\n" +
                "\n" +
                "Yüzünü bile görmek istemiyorum\n" +
                "Yoluma çıkmasan iyi edersin\n" +
                "Sözlerim sana ağır mı geldi?\n" +
                "Kalbini mi kırdım? afedersin"))
        sarkiListesi.add(Sarki("Aşkın Nur Yengi - Ay İnanmıyorum", R.drawable.ay_inanmiyorum_resim, R.raw.ay_inanmiyorum_askin_nur_yengi, "Bir volkan kopuyor yine bedenimde\n" +
                "Anlamsız sızılar içimde\n" +
                "Saklarım sevdamı gücüm yetmese bile\n" +
                "Yangınımın içinde\n" +
                "Saklarım sevdamı gücüm yetmese bile\n" +
                "Yangınımın içinde\n" +
                "Bir hasret büyüyor yine yüreğimde\n" +
                "Sebepsiz heceler dilimde\n" +
                "Tutarım sevdamı kalbim ağlasa bile\n" +
                "Gözyaşımın içinde\n" +
                "Tutarım sevdamı kalbim ağlasa bile\n" +
                "Gözyaşımın içinde\n" +
                "Ay inanmıyorum ay inanmıyorum\n" +
                "Ay inanmıyorum\n" +
                "Aşka çıldırdım dönendim durdum\n" +
                "Yandım kavruldum\n" +
                "Deli sevdaymış yolu bilmezmiş\n" +
                "Zora gelmezmiş ay inanmıyorum\n" +
                "Sevmişim boşuna bakmadan yaşına\n" +
                "Darısı başına ay inanmıyorum\n" +
                "Bir volkan kopuyor yine bedenimde\n" +
                "Anlamsız sızılar içimde\n" +
                "Saklarım sevdamı gücüm yetmese bile\n" +
                "Yangınımın içinde\n" +
                "Saklarım sevdamı gücüm yetmese bile\n" +
                "Yangınımın içinde\n" +
                "Ay inanmıyorum ay inanmıyorum\n" +
                "Ay inanmıyorum\n" +
                "Aşka çıldırdım dönendim durdum\n" +
                "Yandım kavruldum\n" +
                "Deli sevdaymış yolu bilmezmiş\n" +
                "Zora gelmezmiş ay inanmıyorum\n" +
                "Sevmişim boşuna bakmadan yaşına\n" +
                "Darısı başına ay inanmıyorum"))
        sarkiListesi.add(Sarki("Mustafa Sandal - Aya Benzer", R.drawable.aya_benzer_resim, R.raw.aya_benzer_mustafa_sandal, "Ben dönerim etrafında\n" +
                "Hiç kimse fark etmez\n" +
                "Aşk bu, affetmez\n" +
                "Işıkların sönerse\n" +
                "Hep dönerim etrafında\n" +
                "Hiç kimse fark etmez\n" +
                "Aşk bu, göstermez\n" +
                "Rüyaların biterse\n" +
                "İyi dinle\n" +
                "Duyarsın sesimi uzaklardan\n" +
                "Dinle\n" +
                "En kuytu acılardan\n" +
                "Kalbinde\n" +
                "Yoruldunsa yolculuklardan\n" +
                "Vazgeç artık yıldızlardan\n" +
                "Aya benzer yüreğim\n" +
                "E doğal olarak takipteyim\n" +
                "Ah, şu kaderi çözersem eğer\n" +
                "Bekle, geliyorum, aşkım\n" +
                "Aya benzer yüreğim\n" +
                "E doğal olarak takipteyim\n" +
                "Ah, şu kaderi yenersem eğer\n" +
                "Seni seviyorum, aşkım\n" +
                "Ben dönerim etrafında\n" +
                "Hiç kimse fark etmez\n" +
                "Aşk bu, affetmez\n" +
                "Işıkların sönerse\n" +
                "Hep dönerim etrafında\n" +
                "Hiç kimse fark etmez\n" +
                "Aşk bu, göstermez\n" +
                "Rüyaların biterse\n" +
                "İyi dinle\n" +
                "Duyarsın sesimi uzaklardan\n" +
                "Dinle\n" +
                "En kuytu acılardan\n" +
                "Kalbinde\n" +
                "Yoruldunsa yolculuklardan\n" +
                "Vazgeç artık yıldızlardan\n" +
                "Aya benzer yüreğim\n" +
                "E doğal olarak takipteyim\n" +
                "Ah, şu kaderi çözersem eğer\n" +
                "Bekle, geliyorum, aşkım\n" +
                "Aya benzer yüreğim\n" +
                "E doğal olarak takipteyim\n" +
                "Ah, şu kaderi yenersem eğer\n" +
                "Seni seviyorum, aşkım\n" +
                "Aya benzer\n" +
                "Aya benzer\n" +
                "Aya benzer\n" +
                "Aya benzer yüreğim\n" +
                "E doğal olarak takipteyim\n" +
                "Ah, şu kaderi çözersem eğer\n" +
                "Bekle, geliyorum, aşkım\n" +
                "Aya benzer yüreğim\n" +
                "E doğal olarak takipteyim\n" +
                "Ah, şu kaderi yenersem eğer\n" +
                "Seni seviyorum, aşkım"))
        sarkiListesi.add(Sarki("Don Omar - Danza Kuduro", R.drawable.danza_kuduro_resim, R.raw.danza_kuduro, "Danza Kuduro!"))
        sarkiListesi.add(Sarki("Gala - Freed From Desire", R.drawable.freed_from_resim, R.raw.freed_from_desire, "My love has got no money, he's got his strong beliefs\n" +
                "My love has got no power, he's got his strong beliefs\n" +
                "My love has got no fame, he's got his strong beliefs\n" +
                "My love has got no money, he's got his strong beliefs\n" +
                "Want more and more, people just want more and more\n" +
                "Freedom and love, what he's looking for\n" +
                "Want more and more, people just want more and more\n" +
                "Freedom and love, what he's looking for\n" +
                "Freed from desire, mind and senses purified\n" +
                "Freed from desire, mind and senses purified\n" +
                "Freed from desire, mind and senses purified\n" +
                "Freed from desire\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na\n" +
                "My love has got no money, he's got his strong beliefs\n" +
                "My love has got no power, he's got his strong beliefs\n" +
                "My love has got no fame, he's got his strong beliefs\n" +
                "My love has got no money, he's got his strong beliefs\n" +
                "Want more and more, people just want more and more\n" +
                "Freedom and love, what he's looking for\n" +
                "Want more and more, people just want more and more\n" +
                "Freedom and love, what he's looking for\n" +
                "Freed from desire, mind and senses purified\n" +
                "Freed from desire, mind and senses purified\n" +
                "Freed from desire, mind and senses purified\n" +
                "Freed from desire\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na\n" +
                "Na-na-na-na-na, na-na, na-na-na, na-na-na"))
        sarkiListesi.add(Sarki("Emel Müftüoğlu - Hovarda", R.drawable.hovarda_resim, R.raw.hovarda_emel_muftuoglu, "Hüküm giymiş hayaller\n" +
                "Görünmez uzaklarla\n" +
                "Günah bunun neresinde\n" +
                "Sarıldık tuzaklarla\n" +
                "Yine de aşk boyun eğmez\n" +
                "Yine de aşk boyun eğmez\n" +
                "Yine de aşk boyun eğmez\n" +
                "Yasaklarla\n" +
                "A ciğerim söyle neyleyelim\n" +
                "Sevmeyelim de taşa mı dönelim?\n" +
                "Bu yüreği kimlere gösterelelim\n" +
                "Kim bilir kim bir aşk ile yanar\n" +
                "A ciğerim söyle neyleyelim\n" +
                "Sevmeyelim de taşa mı dönelim?\n" +
                "Bu yüreği kimlere gösterelelim\n" +
                "Kim bilir kim yalan, yalan yalan\n" +
                "Sen arada sırada uğra bana\n" +
                "Hovardayım diye kıyma bana\n" +
                "Fikri firardayım uyma bana\n" +
                "Oyuna gelme aman, aman, aman\n" +
                "Sen arada sırada uğra bana\n" +
                "Hovardayım diye kıyma bana\n" +
                "Fikri firardayım uyma bana\n" +
                "Oyuna gelme aman, aman, aman\n" +
                "Aman aman\n" +
                "Hüküm giymiş hayaller\n" +
                "Görünmez uzaklarla\n" +
                "Günah bunun neresinde\n" +
                "Sarıldık tuzaklarla\n" +
                "Yine de aşk boyun eğmez\n" +
                "Yine de aşk boyun eğmez\n" +
                "Yine de aşk boyun eğmez\n" +
                "Yasaklarla\n" +
                "A ciğerim söyle neyleyelim\n" +
                "Sevmeyelim de taşa mı dönelim?\n" +
                "Bu yüreği kimlere gösterelim\n" +
                "Kim bilir kimdir aşk ile yanan\n" +
                "A ciğerim söyle neyleyelim\n" +
                "Sevmeyelim de taşa mı dönelim\n" +
                "Bu yüreği kimlere gösterelim\n" +
                "Kim bilir kim yalan, yalan, yalan\n" +
                "Sen arada sırada uğra bana\n" +
                "Hovardayım diye kıyma bana\n" +
                "Fikri firardayım uyma bana\n" +
                "Oyuna gelme aman, aman, aman\n" +
                "Sen arada sırada uğra bana\n" +
                "Hovardayım diye kıyma bana\n" +
                "Fikri firardayım uyma bana\n" +
                "Oyuna gelme aman, aman, aman"))
        sarkiListesi.add(Sarki("Mustafa Sandal - İndir", R.drawable.indir_resim, R.raw.indir_mustafa_sandal, "\n" +
                "Sende bir sürü\n" +
                "Değişiklik var\n" +
                "Bakalım nereye kadar\n" +
                "\n" +
                "Korkma her şeyin\n" +
                "Bir çaresi var\n" +
                "Görüşürüz ölene kadar\n" +
                "\n" +
                "Sende bir sürü\n" +
                "Değişiklik var\n" +
                "Bakalım nereye kadar\n" +
                "\n" +
                "Korkma her şeyin\n" +
                "Bir çaresi var\n" +
                "Görüşürüz ölene kadar\n" +
                "\n" +
                "Terk edilmek çok zormuş\n" +
                "Vazgeçilmek çok zormuş\n" +
                "İnsan aşktan resmen soğuyormuş\n" +
                "\n" +
                "İndir, aşkını daha daha indir\n" +
                "İndir, terk edilmek bedava\n" +
                "İndir, aşkını daha daha indir\n" +
                "İndir, vazgeçilmek bedava\n" +
                "\n" +
                "Sende bir sürü\n" +
                "Değişiklik var\n" +
                "Bakalım nereye kadar\n" +
                "\n" +
                "Korkma her şeyin\n" +
                "Bir çaresi var\n" +
                "Görüşürüz ölene kadar\n" +
                "\n" +
                "Sende bir sürü\n" +
                "Değişiklik var\n" +
                "Bakalım nereye kadar\n" +
                "\n" +
                "Korkma her şeyin\n" +
                "Bir çaresi var\n" +
                "Görüşürüz ölene kadar\n" +
                "\n" +
                "Terk edilmek çok zormuş\n" +
                "Vazgeçilmek çok zormuş\n" +
                "İnsan aşktan resmen soğuyormuş\n" +
                "\n" +
                "İndir, aşkını daha daha indir\n" +
                "İndir, terk edilmek bedava\n" +
                "İndir, aşkını daha daha indir\n" +
                "İndir, vazgeçilmek bedava\n" +
                "Vazgeçilmek bedava\n" +
                "\n" +
                "İndir, aşkını daha daha indir\n" +
                "İndir, terk edilmek bedava\n" +
                "İndir, aşkını daha daha indir\n" +
                "İndir, vazgeçilmek bedava"))
        sarkiListesi.add(Sarki("Hande Ünsal - Nerdesin", R.drawable.nerdesin_resim, R.raw.nerdesin_hande_unsal, "Al beni götür sana\n" +
                "Sal, bırak akışına\n" +
                "Mantığa akla sığmaz\n" +
                "Sana bir deli kanar anca\n" +
                "Böyle ağır ceza olmaz\n" +
                "Beni sensizlikle sınama\n" +
                "Nerdesin öbür yarım?\n" +
                "Anbean zarardayım\n" +
                "Hâlimi âlime sor\n" +
                "Yarına çıkar mıyım?\n" +
                "Nerdesin öbür yarım?\n" +
                "Anbean zarardayım\n" +
                "Eller ağlatır seni\n" +
                "Ben sana kıyar mıyım?\n" +
                "Böyle ağır ceza olmaz\n" +
                "Beni sensizlikle sınama\n" +
                "Nerdesin öbür yarım?\n" +
                "Anbean zarardayım\n" +
                "Hâlimi âlime sor\n" +
                "Yarına çıkar mıyım?\n" +
                "Nerdesin öbür yarım?\n" +
                "Anbean zarardayım\n" +
                "Eller ağlatır seni\n" +
                "Ben sana kıyar mıyım?\n" +
                "Ben sana kıyar mıyım?\n" +
                "Nerdesin öbür yarım?\n" +
                "Anbean zarardayım\n" +
                "Hâlimi âlime sor\n" +
                "Yarına çıkar mıyım?\n" +
                "Nerdesin öbür yarım?\n" +
                "Anbean zarardayım\n" +
                "Eller ağlatır seni\n" +
                "Ben sana kıyar mıyım?"))
        sarkiListesi.add(Sarki("Mustafa Sandal - Pazara Kadar", R.drawable.pazara_kadar_resim, R.raw.pazara_kadar_mustafa_sandal, "Aşkına kurban olayım, olayım\n" +
                "Mahşere gel de, geleyim, geleyim\n" +
                "Tek sözün yeter can feda sana\n" +
                "Her şeyim senin, uğruna öleyim\n" +
                "Canımı vereyim\n" +
                "Tek söz yeter can feda sana\n" +
                "Her şeyim senin, uğruna öleyim\n" +
                "Canımı vereyim\n" +
                "Pazara kadar değil, mezara kadar\n" +
                "Gelirim senle Fizan'a kadar\n" +
                "Ayrılmak yok en son gün bile\n" +
                "Tarih bizi yazana kadar\n" +
                "Pazara kadar değil, mezara kadar\n" +
                "Gelirim senle Fizan'a kadar\n" +
                "Ayrılmak yok en son gün bile\n" +
                "Tarih bizi yazana kadar\n" +
                "Sevmişim seni, vazgeçer miyim?\n" +
                "Yerini kimse alamaz, alamaz\n" +
                "Sen kalbimdesin, dilimde değil\n" +
                "Bu ömrüm senin, yoluna sereyim\n" +
                "Canımı vereyim\n" +
                "Sen kalbimdesin, dilimde değil\n" +
                "Bu ömrüm senin, yoluna sereyim\n" +
                "Canımı vereyim\n" +
                "Pazara kadar değil, mezara kadar\n" +
                "Gelirim senle Fizan'a kadar\n" +
                "Ayrılmak yok en son gün bile\n" +
                "Tarih bizi yazana kadar\n" +
                "Pazara kadar değil, mezara kadar\n" +
                "Gelirim senle Fizan'a kadar\n" +
                "Ayrılmak yok en son gün bile\n" +
                "Tarih bizi yazana kadar\n" +
                "Pazara kadar değil, mezara kadar\n" +
                "Gelirim senle Fizan'a kadar\n" +
                "Ayrılmak yok en son gün bile\n" +
                "Tarih bizi yazana kadar\n" +
                "Pazara kadar değil, mezara kadar\n" +
                "Gelirim senle Fizan'a kadar\n" +
                "Ayrılmak yok en son gün bile\n" +
                "Tarih bitti yazana kadar"))
        sarkiListesi.add(Sarki("Hande Yener - Sopa", R.drawable.sopa_resim, R.raw.sopa_hande_yener_remix, "Her günahın bedeli var\n" +
                "Bunu zaten ödedim\n" +
                "Her delinin bir sebebi var\n" +
                "Bunu zaten söyledim\n" +
                "\n" +
                "İçimdeki yanlışın zinciri\n" +
                "Kopa kopa durur\n" +
                "Ama aşk böyledir\n" +
                "Önce sevdirir\n" +
                "\n" +
                "Sonra sopa sopa vurur\n" +
                "Günaydın geç uyandın\n" +
                "Ama bitti\n" +
                "Aslında geç bile kaldım\n" +
                "Zor uyandım ama geçti\n" +
                "İlacın etkisi\n" +
                "Günaydın geç uyandın\n" +
                "Ama bitti\n" +
                "Aslında geç bile kaldım\n" +
                "Zor uyandım ama geçti\n" +
                "İlacın etkisi yok\n" +
                "\n" +
                "Her günahın bedeli var\n" +
                "Bunu zaten ödedim\n" +
                "Her delinin bir sebebi var\n" +
                "Bunu zaten söyledim\n" +
                "\n" +
                "İçimdeki yanlışın zinciri\n" +
                "Kopa kopa durur\n" +
                "Ama aşk böyledir\n" +
                "Önce sevdirir\n" +
                "\n" +
                "Sonra sopa sopa vurur\n" +
                "Günaydın geç uyandın\n" +
                "Ama bitti\n" +
                "Aslında geç bile kaldım\n" +
                "Zor uyandım ama geçti\n" +
                "İlacın etkisi\n" +
                "Günaydın geç uyandın\n" +
                "Ama bitti\n" +
                "Aslında geç bile kaldım\n" +
                "Zor uyandım ama geçti\n" +
                "İlacın etkisi\n" +
                "İlacın etkisi\n" +
                "Günaydın geç uyandın\n" +
                "Ama bitti\n" +
                "Aslında geç bile kaldım\n" +
                "Zor uyandım ama geçti\n" +
                "Günaydın\n"))
        sarkiListesi.add(Sarki("Gülşen - Ya Tutarsa", R.drawable.ya_tutarsa_resim, R.raw.ya_tutarsa_gulsen, "İçimde hiç art niyet yok ben böyleyim\n" +
                "Günah çıkarmak amacım değil söyleyim\n" +
                "İçimde hiç art niyet yok ben böyleyim\n" +
                "Günah çıkarmak amacım değil söyleyim\n" +
                "Ben ne mi yaptım Allah'ım\n" +
                "Aşkın içine düştüm kaldım\n" +
                "Hoca Nasrettin gibi gönüllere maya çaldım\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da aşk el verirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da biri denk gelirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da aşk el verirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da biri denk gelirse\n" +
                "İçimde hiç art niyet yok ben böyleyim\n" +
                "Günah çıkarmak amacım değil söyleyim\n" +
                "İçimde hiç art niyet yok ben böyleyim\n" +
                "Günah çıkarmak amacım değil söyleyim\n" +
                "Ben ne mi yaptım Allah'ım\n" +
                "Aşkın içine düştüm kaldım\n" +
                "Hoca Nasrettin gibi gönüllere maya çaldım\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da aşk el verirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da biri denk gelirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da aşk el verirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da biri denk gelirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da aşk el verirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da biri denk gelirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da aşk el verirse\n" +
                "Ya tutarsa, ya tutarsa, ya tutar da biri denk gelirse"))
        sarkiListesi.add(Sarki("Hande Yener - Yalanın Batsın", R.drawable.yalanin_batsin_resim, R.raw.yalanin_batsin_hande_yener, "Sorsam bana benden yakındın\n" +
                "Şimdi neden uzaktasın?\n" +
                "Hayal kurup hep inandırdın\n" +
                "Yalanın batsın, yalancısın\n" +
                "Sorsam bana benden yakındın\n" +
                "Şimdi neden uzaktasın?\n" +
                "Hayal kurup hep inandırdın\n" +
                "Yalanın batsın, yalancısın\n" +
                "\"Kapına köleyim\" desen inanır mıyım?\n" +
                "Yalvarırken seni görsem inanır mıyım?\n" +
                "Yeni aşk hayatında mutluluk dilerim\n" +
                "Dönme sakın geri, çok gülerim\n" +
                "\"Kapına köleyim\" desen inanır mıyım?\n" +
                "Yalvarırken seni görsem inanır mıyım?\n" +
                "Yeni aşk hayatında mutluluk dilerim\n" +
                "Dönme sakın geri, çok gülerim\n" +
                "Sorsam bana benden yakındın\n" +
                "Şimdi neden uzaktasın?\n" +
                "Hayal kurup hep inandırdın\n" +
                "Yalanın batsın, yalancısın\n" +
                "Sorsam bana benden yakındın\n" +
                "Şimdi neden uzaktasın?\n" +
                "Hayal kurup hep inandırdın\n" +
                "Yalanın batsın, yalancısın\n" +
                "\"Kapına köleyim\" desen inanır mıyım?\n" +
                "Yalvarırken seni görsem inanır mıyım?\n" +
                "Yeni aşk hayatında mutluluk dilerim\n" +
                "Dönme sakın geri, çok gülerim\n" +
                "\"Kapına köleyim\" desen inanır mıyım?\n" +
                "Yalvarırken seni görsem inanır mıyım?\n" +
                "Yeni aşk hayatında mutluluk dilerim\n" +
                "Dönme sakın geri, çok gülerim\n" +
                "\"Kapına köleyim\" desen inanır mıyım?\n" +
                "Yalvarırken seni görsem inanır mıyım?\n" +
                "Yeni aşk hayatında mutluluk dilerim\n" +
                "Dönme sakın geri, çok gülerim"))
        sarkiListesi.add(Sarki("Sezen Aksu - Yansın İstanbul", R.drawable.yansin_istanbul_resim, R.raw.yansin_istanbul_sezen_aksu_remix, "Suyun kıyısında\n" +
                "Keder kuyusunda\n" +
                "Bitmedi gitti iç iç\n" +
                "Hatırla hatırla\n" +
                "Alacalı ışıklar\n" +
                "Uzanıyor sahile\n" +
                "Akrebi, yelkovanı\n" +
                "Vuruyor tam kalbe\n" +
                "Ah vefasız\n" +
                "Ah kitapsız\n" +
                "Sen de koyup gittin\n" +
                "Bitmedi ağla ağla\n" +
                "Ah vefasız\n" +
                "Ah kitapsız\n" +
                "Sen de koyup gittin\n" +
                "Bitmedi ağla ağla\n" +
                "Yansın İstanbul bu gece\n" +
                "Külleri savrulsun\n" +
                "Senin de o taştan kalbin\n" +
                "Cayır cayır kavrulsun\n" +
                "Yansın İstanbul bu gece\n" +
                "Külleri savrulsun\n" +
                "Senin de o taştan kalbin\n" +
                "Cayır cayır kavrulsun\n" +
                "Şişenin dibinde\n" +
                "Sebebi derinde\n" +
                "Elim kolum bağlı\n" +
                "Olmasa ne fayda?\n" +
                "Ne birinci sayfa\n" +
                "Ne sevdalı tayfa\n" +
                "Hiç umut yok bu gece\n" +
                "Geçiriniz kayda\n" +
                "Ah vefasız\n" +
                "Ah kitapsız\n" +
                "Sen de koyup gittin\n" +
                "Bitmedi ağla ağla\n" +
                "Yansın İstanbul bu gece\n" +
                "Külleri savrulsun\n" +
                "Senin de o taştan kalbin\n" +
                "Cayır cayır kavrulsun\n" +
                "Yansın İstanbul bu gece\n" +
                "Külleri savrulsun\n" +
                "Senin de o taştan kalbin\n" +
                "Cayır cayır kavrulsun\n" +
                "Yansın İstanbul bu gece\n" +
                "Külleri savrulsun\n" +
                "Senin de o taştan kalbin\n" +
                "Cayır cayır kavrulsun\n" +
                "Yansın İstanbul bu gece\n" +
                "Külleri savrulsun\n" +
                "Senin de o taştan kalbin\n" +
                "Cayır cayır kavrulsun"))
    }
}

return sarkiListesi
}
}

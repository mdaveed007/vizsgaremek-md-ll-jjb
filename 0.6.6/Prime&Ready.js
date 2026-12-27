var husok = {
    hatszin: {
        nev: "Hátszín steak",
        alapKep: "1hatszin.jpg",
        ar: 4800,
        leiras: "Klasszikus, telt ízű marhahús szelet frissen sütve, amelyet a marha gerincének hátsó részéből vágunk. Karakteres textúrája és a szélén futó vékony zsírréteg sütés közben gazdag, szaftos aromát ad a húsnak. Ideális választás azoknak, akik a hagyományos, tartalmas steakélményt keresik."
    },
    rostelyos: {
        nev: "Rostélyos steak",
        alapKep: "2rostelyos.jpg",
        ar: 6000,
        leiras: "Szaftos, enyhén márványozott marhasteak, amelyet a finom belső zsírszövetek tesznek különösen omlóssá. Magas hőfokon kérgesítve minden falatban megőrzi természetes nedvességtartalmát és telt, marhás karakterét. Frissen őrölt borssal és tengeri sópehellyel tálalva nyújtja a legtisztább ízeket."
    },
    belszin: {
        nev: "Bélszín steak",
        alapKep: "3belszin.jpg",
        ar: 7500,
        leiras: "Különösen puha, sovány marhahús érme, amely a marha legnemesebb és legomlósabb izomrészéből származik. Zsírtartalma minimális, textúrája pedig szinte vajpuha, így minden egyes vágásnál könnyedén enged a késnek. Finom, visszafogott ízvilága miatt a legnépszerűbb klasszikus fogásunk."
    },
    tbone: {
        nev: "T-Bone steak",
        alapKep: "4tbone.jpg",
        ar: 10000,
        leiras: "Csontos marhasteak, amely egyetlen látványos szeletben egyesíti a karakteres hátszínt és a vajpuha bélszínt. A jellegzetes T-alakú csont sütés közben plusz mélységet és zamatot ad a húsnak. Két eltérő textúra találkozik benne, így minden falat új élményt kínál."
    },
    tomahawk: {
        nev: "Tomahawk steak",
        alapKep: "5tomahawk.jpg",
        ar: 9500,
        leiras: "Vastag, szaftos rostélyos hosszú bordacsonttal tálalva, amely nemcsak megjelenésében impozáns, de ízében is kiemelkedő. A hosszú csont segít egyenletesen megtartani a hőt sütés közben, miközben a gazdag márványozottság belül elképesztően puhává teszi a húst. Igazi nagyágyú a kiadós steakek kedvelőinek."
    },
    farto: {
        nev: "Fartő steak",
        alapKep: "6farto.jpg",
        ar: 12000,
        leiras: "Karakteres ízű, tartalmas marhaszelet, amelyet a marha combjának felső, soványabb, mégis rendkívül zamatos részéből készítünk. Rostosabb szerkezete miatt kiválóan tartja a fűszereket és a pácokat, sütés után pedig telt, férfias húsízt ad. Kiváló választás, ha egy masszív, laktató steakre vágysz."
    },
    wagyu: {
        nev: "Wagyu Ribeye",
        alapKep: "7wagyu.jpg",
        ar: 42000,
        leiras: "Kivételesen márványozott, omlós japán prémium marhasteak, amely világszerte a gasztronómia csúcsát képviseli. A hús szövetei között pókhálószerűen eloszló finom zsírréteg már alacsony hőmérsékleten is elolvad, így a steak szinte elomlik a szájban. Selymes textúrája és édeskés, gazdag aromája teljesen egyedülálló élményt nyújt."
    },
    porterhouse: {
        nev: "Porterhouse steak",
        alapKep: "8porterhouse.jpg",
        ar: 36000,
        leiras: "Extra méretű, csontos marhasteak bőséges bélszínrésszel, amely a T-Bone még tekintélyesebb, prémium változata. A gerinc hátsó szakaszából vágva jóval nagyobb bélszín- és hátszínszeletet kínál egyetlen hatalmas darabban. Kifejezetten azoknak készült, akik nem szeretnének választani a két legnemesebb húsrész között."
    },
    chateaubriand: {
        nev: "Chateaubriand",
        alapKep: "9chateaubriand.jpg",
        ar: 38000,
        leiras: "A bélszín legnemesebb, vastag középső részéből vágott különlegesség, amelyet kíméletesen, egyben sütünk tökéletesre. Vastagságának köszönhetően kívül finom pirult kérget kap, miközben a belseje végig egyenletesen rózsaszín és szaftos marad. A klasszikus francia konyha egyik legünnepélyesebb steakfogása."
    }
};

function veletlenSteakek(db) {
    var kulcsok = Object.keys(husok);
    for (let i = kulcsok.length - 1; i > 0; i--) {
        var j = Math.floor(Math.random() * (i + 1));
        var csere = kulcsok[i];
        kulcsok[i] = kulcsok[j];
        kulcsok[j] = csere;
    }
    return kulcsok.slice(0, db);
}

var ajanloHelye = document.getElementById("ajanloKartyak");
if (ajanloHelye) {
    var kivalasztottKulcsok = veletlenSteakek(3);
    var kartyaHtml = "";

    for (let i = 0; i < kivalasztottKulcsok.length; i++) {
        var kulcs = kivalasztottKulcsok[i];
        var elem = husok[kulcs];
        kartyaHtml +=
            '<div class="col-md-4">' +
                '<a href="etel.html?steak=' + kulcs + '" class="kartya-link">' +
                    '<div class="card kartyaegy">' +
                        '<div class="kartya-kep">' +
                            '<img src="mr' + elem.alapKep + '" alt="' + elem.nev + '">' +
                        '</div>' +
                        '<div class="card-body">' +
                            '<h3>' + elem.nev + '</h3>' +
                            '<p>' + elem.leiras.slice(0, 78) + '...</p>' +
                            '<span class="ar">' + elem.ar + ' Ft</span>' +
                        '</div>' +
                    '</div>' +
                '</a>' +
            '</div>';
    }
    ajanloHelye.innerHTML = kartyaHtml;
}

var cimParameterek = new URLSearchParams(window.location.search);
var kivalasztottKulcs = cimParameterek.get("steak");

if (!kivalasztottKulcs || !husok[kivalasztottKulcs]) {
    kivalasztottKulcs = "wagyu";
}

var aktualisHus = husok[kivalasztottKulcs];
var valasztottSutes = "Medium Rare";
var valasztottElotag = "mr";

function kepetFrissit() {
    var kepElem = document.getElementById("huskep");
    if (kepElem) {
        kepElem.src = valasztottElotag + aktualisHus.alapKep;
        kepElem.alt = aktualisHus.nev + " - " + valasztottSutes;
    }
}

if (document.getElementById("husnev")) {
    document.title = "Prime&Ready - " + aktualisHus.nev;
    document.getElementById("husnev").innerHTML = aktualisHus.nev;
    document.getElementById("husleiras").innerHTML = aktualisHus.leiras;
    document.getElementById("husar").innerHTML = aktualisHus.ar + " Ft";
    kepetFrissit();
}

var sutesGombok = document.getElementsByClassName("sutes-opcio");

for (let i = 0; i < sutesGombok.length; i++) {
    sutesGombok[i].onclick = function() {
        for (let j = 0; j < sutesGombok.length; j++) {
            sutesGombok[j].classList.remove("aktiv");
        }
        this.classList.add("aktiv");
        valasztottSutes = this.getAttribute("data-sutes");
        valasztottElotag = this.getAttribute("data-elotag");
        kepetFrissit();
    };
}

var kosarTetelek = [];
var vegosszeg = 0;
var kosarbaGomb = document.getElementById("kosarGomb");

if (kosarbaGomb) {
    kosarbaGomb.onclick = function() {
        var ujTetel = aktualisHus.nev + " - " + valasztottSutes + " (" + aktualisHus.ar + " Ft)";
        kosarTetelek.push(ujTetel);
        vegosszeg += aktualisHus.ar;

        document.getElementById("kosarUzenet").innerHTML =
            "Bekerült a kosárba! Összesen: " + vegosszeg + " Ft (" + kosarTetelek.length + " db)";
        document.getElementById("kosarTartalom").innerHTML = kosarTetelek.join("<br>");
    };
}

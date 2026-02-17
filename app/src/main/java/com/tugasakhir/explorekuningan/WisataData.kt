package com.tugasakhir.explorekuningan

object WisataData {
    val listData: ArrayList<Wisata>
        get() {
            val list = arrayListOf<Wisata>()

            list.add(Wisata(
                "Gedung Perundingan Linggarjati",
                "Sejarah",
                "Tempat bersejarah saksi perjuangan diplomasi Indonesia.",
                "Museum Perundingan Linggajati adalah sebuah museum yang terletak di Desa Linggajati, Kecamatan Cilimus, Kabupaten Kuningan, Jawa Barat. Museum ini didirikan untuk memperingati peristiwa bersejarah Perundingan Linggajati yang terjadi pada tahun 1946-1947 antara pihak Indonesia dan Belanda.",
                R.drawable.img_header_linggarjati,
                R.drawable.img_linggarjati,
                "Museum Perundingan Linggajati diresmikan oleh Presiden Soeharto pada tanggal 11 November 1976, bertepatan dengan peringatan 30 tahun Perundingan Linggajati. Sejak saat itu, museum ini berfungsi sebagai pusat informasi dan edukasi tentang peristiwa penting dalam sejarah diplomasi Indonesia. \n\nDalam perkembangannya, museum ini telah mengalami beberapa kali renovasi dan pemugaran untuk menjaga keaslian bangunan sekaligus meningkatkan fasilitas bagi pengunjung. Museum ini memiliki arsitektur kolonial yang terawat dan taman yang asri."
            ))

            list.add(Wisata(
                "Waduk Darma",
                "Wisata Alam",
                "Waduk luas dengan pemandangan pegunungan yang indah.",
                "Waduk Darma adalah waduk irigasi dan destinasi wisata unggulan di Kuningan, Jawa Barat, yang menawarkan panorama alam sejuk khas pegunungan. Waduk ini dikelilingi oleh bukit dan lembah.",
                R.drawable.img_header_waduk_darma,
                R.drawable.img_waduk_darma, // Foto tambahan
                "Fungsi utama dari waduk darma adalah untuk irigasi pertanian dan PLTA, serta menjadi tempat rekreasi keluarga dengan fasilitas seperti perahu wisata, camping ground, wahana permainan, dan spot foto Instagramable \n\nWaduk Darma menawarkan kombinasi fungsi vital bagi pertanian dengan suasana rekreasi yang menyenangkan, menjadikannya pilihan populer bagi pengunjung dari berbagai kalangan."
            ))

            list.add(Wisata(
                "Curug Putri Palutungan",
                "Wisata Alam",
                "Air terjun cantik di kaki Gunung Ciremai.",
                "Daerah di Jawa Barat yang punya wisata alam air terjun nan indah tidak hanya Bogor dan Bandung saja. Faktanya, di Kuningan juga ada salah satu wisata air terjun memesona yang diberi nama Curug Putri. Curug Putri terletak di kawasan bumi perkemahan Palutungan. Udara yang sejuk dan air terjun yang menyerupai bentuk putri menjadikannya destinasi favorit keluarga.",
                R.drawable.img_header_palutungan,
                R.drawable.img_palutungan,
                "Curug dengan ketinggian mencapai 20 meter ini menyuguhkan sensasi berada di tengah hutan hijau yang sangat asri dengan kondisi udara sejuk. Stres dan penat di kepala seakan langsung sirna saat pertama kali menginjakkan kaki di ‘surga’ tersembunyi ini."
            ))

            list.add(Wisata(
                "Situs Purbakala Cipari",
                "Budaya & Sejarah",
                "Taman purbakala peninggalan zaman megalitikum.",
                "Situs Purbakala Cipari berlokasi di Kelurahan Cipari, Kecamatan Cigugur, Kabupaten Kuningan, Jawa Barat. Situs ini secara resmi telah menjadi salah satu objek wisata yang memiliki nilai edukasi bagi masyarakat. Pada mulanya, Situs Purbakala Cipari merupakan area yang menjadi tempat pemukiman masyarakat. Konon, di area tersebut diperkirakan pernah mengalami dua kali masa pemukiman, yaitu pada masa akhir Neolitikum dan pada masa awal pengenalan bahan perunggu.",
                R.drawable.img_header_cipari,
                R.drawable.img_cipari,
                "Situs ini membuktikan adanya kehidupan prasejarah di Kuningan. Terdapat peti kubur batu, kapak batu, dan museum kecil yang mengedukasi pengunjung tentang kehidupan zaman dahulu."
            ))

            list.add(Wisata(
                "Kolam Ikan Dewa Cigugur",
                "Budaya & Religi",
                "Kolam keramat yang berisi ikan nilem.",
                "Pemandian Cigugur merupakan salah satu objek wisata air yang dimiliki Kabupaten Kuningan, Jawa Barat. Objek wisata air ini memiliki keunikan yang berbeda dengan wisata air lainnya. Jika wisata air pada umumnya hanya menawarkan aktivitas berenang dan bermain air saja, Pemandian Cigugur menawarkan fasilitas liburan lainnya. Satu yang terkenal di sini yaitu relaksasi kaki menggunakan media ikan nilem atau ikan nilem mangut yang bernama latin Osteochilus vittatus. \n\nTerletak di pusat kecamatan Cigugur. Pengunjung bisa berenang bersama ikan yang dikeramatkan oleh penduduk setempat dan menikmati terapi ikan di area yang tersedia.",
                R.drawable.img_header_cigugur,
                R.drawable.img_cigugur,
                "Konon, terciptanya mata air di kolam Cigugur merupakan permintaan Sunan Gunung Jati atau Syekh Maulana Syarif Hidayatullah kepada Allah SWT. Dirinya meminta untuk diberikan mata air guna mengambil wudhu yang dipergunakan sebagai syarat untuk mengucapakan dua kalimat syahadat."
            ))

// 1. ARUNIKA EATERY (Kuliner)
            list.add(Wisata(
                "Arunika Eatery",
                "Kuliner",
                "Cafe estetik dengan nuansa ala Jepang di kaki Gunung Ciremai.",
                "Arunika Eatery adalah destinasi kuliner paling populer saat ini di Kuningan. Terletak di kawasan Cisantana, cafe ini menawarkan konsep outdoor dengan pemandangan pegunungan yang asri dan udara yang sangat sejuk. Arsitektur bangunannya yang kental dengan nuansa kayu ala Jepang menjadikannya magnet bagi para pencari foto estetik.",
                R.drawable.img_arunika_header, // Foto utama (pemandangan/cafe)
                R.drawable.img_arunika,   // Foto tambahan (makanan/sudut jepang)
                "Selain kopi dan camilan, Arunika juga menyediakan area Joglo yang luas serta area 'Little Tokyo' yang sangat mirip dengan suasana di Jepang. Waktu terbaik berkunjung adalah sore hari untuk menikmati kabut tipis atau malam hari untuk melihat kelap-kelip lampu kota Kuningan dari ketinggian."
            ))

// 2. BOTANIKA EATERY (Kuliner)
            list.add(Wisata(
                "Botanika Eatery",
                "Kuliner",
                "Tempat makan modern dengan desain kaca yang ikonik.",
                "Masih di kawasan Cisantana, Botanika Eatery hadir dengan konsep bangunan kaca yang futuristik. Tempat ini menawarkan pengalaman makan di dalam gedung transparan sehingga pengunjung tetap bisa melihat pemandangan hijau di luar dengan jelas tanpa harus kedinginan.",
                R.drawable.img_botanika_header,
                R.drawable.img_botanika,
                "Menu yang ditawarkan sangat beragam, mulai dari makanan tradisional Kuningan hingga sajian Western. Area outdoor-nya juga tertata sangat rapi dengan tribun-tribun kayu yang menghadap langsung ke arah kota, memberikan kesan mewah namun tetap menyatu dengan alam."
            ))

// 3. SANGKAN RESORT AQUA PARK (Wisata Keluarga)
            list.add(Wisata(
                "Sangkan Resort Aqua Park",
                "Wisata Keluarga",
                "Waterpark terbesar di wilayah III Cirebon dengan fasilitas lengkap.",
                "Sangkan Resort Aqua Park adalah pilihan utama bagi keluarga yang ingin bermain air. Tempat ini memiliki berbagai kolam mulai dari kolam arus, kolam ombak, hingga perosotan yang memicu adrenalin seperti Octopus Slide. Fasilitasnya sangat lengkap termasuk penginapan dan restoran di dalam area wisata.",
                R.drawable.img_sangkan_header,
                R.drawable.img_sangkan,
                "Keunggulan utama di sini adalah airnya yang bersih dan segar. Selain wahana air, terdapat juga area mini zoo dan taman bermain yang membuat anak-anak betah berlama-lama. Sangat cocok sebagai destinasi liburan akhir pekan bersama keluarga besar."
            ))

// 4. BUMI PELANGI KUNINGAN (Wisata Keluarga)
            list.add(Wisata(
                "Bumi Pelangi Kuningan",
                "Wisata Keluarga",
                "Pemandian air pegunungan dengan dekorasi warna-warni yang ceria.",
                "Bumi Pelangi terletak di kaki Gunung Ciremai, tepatnya di Desa Babakanmulya. Tempat ini unik karena kolam-kolamnya dibangun berundak mengikuti kontur bukit dan dicat warna-warni layaknya pelangi. Airnya berasal langsung dari mata air pegunungan yang murni tanpa kaporit.",
                R.drawable.img_bumi_pelangi_header,
                R.drawable.img_bumi_pelangi,
                "Udara di sini sangat bersih dan menyegarkan. Pengunjung bisa berenang sambil menikmati pemandangan tebing Gunung Ciremai yang megah di depan mata. Jalur menuju lokasi juga menyuguhkan pemandangan kebun penduduk yang hijau dan asri."
            ))

// 5. LEMBAH CILENGKRANG (Wisata Alam)
            list.add(Wisata(
                "Lembah Cilengkrang",
                "Wisata Alam",
                "Petualangan alam lengkap dengan air terjun dan pemandian air panas.",
                "Lembah Cilengkrang menawarkan paket lengkap wisata alam bagi para petualang. Di sini terdapat beberapa air terjun cantik seperti Curug Sabuk. Daya tarik utamanya adalah kolam pemandian air panas alami yang berada di tengah hutan, sangat berkhasiat untuk merilekskan otot setelah berjalan jauh.",
                R.drawable.img_cilengkrang_header,
                R.drawable.img_cilengkrang,
                "Untuk mencapai lokasi, pengunjung perlu melakukan trekking ringan melintasi hutan yang masih terjaga keasriannya. Di sepanjang jalan, jika beruntung, Anda bisa melihat elang jawa atau monyet yang bergelantungan, menjadikannya surga bagi para pecinta ekowisata."
            ))

            return list
        }
}
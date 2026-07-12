-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 10 Jul 2026 pada 13.15
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `poslan`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `anggota`
--

CREATE TABLE `anggota` (
  `id` int(11) NOT NULL,
  `nik` bigint(20) NOT NULL,
  `nama` varchar(50) NOT NULL,
  `jk` enum('Laki-laki','Perempuan') NOT NULL,
  `usia` date NOT NULL,
  `alamat` varchar(200) NOT NULL,
  `no_hp` char(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `anggota`
--

INSERT INTO `anggota` (`id`, `nik`, `nama`, `jk`, `usia`, `alamat`, `no_hp`) VALUES
(1, 3175031201040005, 'Muhammad Sandri Aditya', 'Laki-laki', '2004-01-12', 'Cawang, Jakarta Timur', '081218020975'),
(2, 3175021101050001, 'Arel', 'Laki-laki', '2005-01-11', 'Cibubur, Jakarta Timur', '085746983512'),
(3, 3192837465281726, 'Airlangga Rizky Saputra', 'Laki-laki', '2005-03-17', 'Bekasi, Tambun Selatan', '085881762834'),
(4, 3524836451904625, 'Widya Astuti', 'Perempuan', '2002-12-28', 'Pasar Minggu', '085677654432'),
(5, 3746593847736452, 'Ahmad Fauzi', 'Laki-laki', '2010-07-01', 'Cakung', '087788374658'),
(6, 35468465760091483, 'Rizky Saputra', 'Laki-laki', '2009-10-15', 'Kranji', '085787655542'),
(7, 3456112345637860, 'Jennie', 'Perempuan', '2011-07-13', 'Cilincing', '081236457794'),
(8, 3456788906543875, 'Sulthan Zahra', 'Laki-laki', '2004-06-15', 'Jakarta Utara', '081233746596'),
(9, 3174450001567890, 'Jefran Aditya', 'Laki-laki', '2004-11-22', 'Pasar Rebo', '08124569091'),
(10, 31746677000865102, 'Annisa Heryanti', 'Perempuan', '2003-05-03', 'Jatinegara', '085591250846'),
(11, 3174450000126785, 'Luna Maya', 'Perempuan', '2005-06-05', 'Kqmpung Melayu', '087710876751'),
(12, 3174665879996500, 'Pratama Givan', 'Laki-laki', '2005-01-16', 'Cipinag', '085655808812'),
(13, 31746650007654125, 'Jelita Anggraini', 'Perempuan', '2003-12-02', 'Ciracas', '081234568651'),
(14, 317400056789715670, 'Tania Azzahra', 'Perempuan', '2008-07-16', 'Ragunan', '087765431098'),
(15, 31740450015675001, 'Faiz Gavin', 'Laki-laki', '2008-09-22', 'Cakung', '081255098761'),
(16, 3174097690001256, 'Febrian ', 'Perempuan', '2007-07-19', 'Jagakarsa', '085670018765'),
(17, 31745009875454601, 'Agustina', 'Perempuan', '2010-08-09', 'Rawamangun', '081250098766'),
(18, 327601128000888, 'Kun Anta', 'Laki-laki', '2005-10-05', 'Kelapa Nunggal', '08977886232344'),
(19, 3166738292281600, 'Putri Tanjung', 'Perempuan', '2006-05-02', 'Kampung Rambutan', '0812214456789'),
(20, 3275000477723409, 'Kartika Cahya ', 'Perempuan', '2007-03-01', 'Pasar Senen', '08833220987652');

-- --------------------------------------------------------

--
-- Struktur dari tabel `imt`
--

CREATE TABLE `imt` (
  `id_anggota` int(11) NOT NULL,
  `berat_badan` int(11) NOT NULL,
  `tinggi_badan` int(11) NOT NULL,
  `keterangan` varchar(200) NOT NULL,
  `tgl_pemeriksaan` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `imt`
--

INSERT INTO `imt` (`id_anggota`, `berat_badan`, `tinggi_badan`, `keterangan`, `tgl_pemeriksaan`) VALUES
(2, 50, 160, 'Normal', '2026-07-14'),
(1, 70, 180, 'Sehat', '2026-07-07'),
(4, 56, 156, 'Sehat', '2026-06-08'),
(5, 70, 180, 'Sehat', '2026-07-01'),
(7, 50, 160, 'Sehat', '2026-07-06'),
(3, 52, 165, 'Sehat', '2026-06-28'),
(6, 110, 160, 'Obesitas', '2026-07-03'),
(8, 60, 170, 'Sehat', '2026-07-01'),
(9, 100, 165, 'Obesitas', '2026-07-01'),
(10, 55, 153, 'Sehat', '2026-07-11'),
(11, 65, 185, 'Sehat', '2026-07-02'),
(12, 40, 165, 'Kurang gizi', '2026-07-05'),
(13, 95, 150, 'Obesitas', '2026-07-09'),
(14, 67, 170, 'Sehat', '2026-07-02'),
(15, 60, 155, 'Sehat', '2026-07-07'),
(16, 98, 160, 'Obesitas', '2026-07-04'),
(17, 60, 160, 'Sehat', '2026-07-06'),
(18, 40, 140, 'Kurus', '2026-07-10');

-- --------------------------------------------------------

--
-- Struktur dari tabel `kegiatan`
--

CREATE TABLE `kegiatan` (
  `id_kegiatan` int(11) NOT NULL,
  `target` int(11) NOT NULL,
  `catatan` varchar(200) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `kegiatan`
--

INSERT INTO `kegiatan` (`id_kegiatan`, `target`, `catatan`) VALUES
(1, 50, 'anak remaja usia 12 - 17 tahun'),
(2, 100, 'melakukan penyuluhan kesehatan mental kepada para remaja'),
(3, 100, 'melakukan penyuluhan kepada para remaja agar tidak melakukan seks bebas'),
(4, 50, 'imunisasi pada bbayi agar tetap sehat'),
(5, 50, 'imunisasi pada balita agar terhindar dari erbagai macam penyakit'),
(6, 100, 'melakukan penyuluhan kesehatan kepada para bayi agar mereka tetap terhindar dari berbagai macam penyakit'),
(7, 50, 'melakukan pengecekan gizi dan kesehatan kepada para remaja'),
(8, 100, 'sesu edukasi dan tanya jawab tentang kesehatan'),
(9, 100, 'sesi edukasi dan tanya jawab kepada ibu hamil agar tetap menjaga kesehatan demi keselamatan para bayi'),
(10, 50, 'pengecekan rutin kesehatan dan gizi papra bayi agar tetap sehat'),
(11, 50, 'penyuluhan bulanan kepada para remaja'),
(12, 100, 'edukasi kepada bayi agar tetap sehat dan terhindar dari berbagai penyakit'),
(13, 50, 'imunisasi rutin bulanan bagi para remaja'),
(14, 100, 'seminar untuk ibu hamil agar terhindar dari berbagai macam penyakit demi keselamatan para bayi'),
(15, 50, 'imunisasi bulanan\n'),
(16, 50, 'Mengatur Keuangan '),
(17, 20, 'Program Hamil Agar  Anak Tetap Sehat'),
(18, 40, 'Mencegah Balita Terkena Stunting'),
(19, 15, 'edukasi');

-- --------------------------------------------------------

--
-- Struktur dari tabel `petugas`
--

CREATE TABLE `petugas` (
  `id_petugas` int(11) NOT NULL,
  `nama` varchar(50) NOT NULL,
  `usia` date NOT NULL,
  `jabatan` char(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `petugas`
--

INSERT INTO `petugas` (`id_petugas`, `nama`, `usia`, `jabatan`) VALUES
(1, 'admin', '2005-01-11', 'admin'),
(2, 'Arel Setyo', '2005-01-11', 'Kader'),
(3, 'Novi Novita', '1997-06-01', 'Dokter'),
(4, 'Haura', '2005-10-10', 'Kader'),
(5, 'Annisa', '2007-09-22', 'Kader'),
(6, 'Amel', '2001-05-07', 'Perawat'),
(7, 'Lana', '2010-07-14', 'Kader'),
(8, 'Bella', '2000-07-07', 'Perawat'),
(9, 'Mahfud', '2007-04-25', 'Kader'),
(10, 'Diaz Ajie', '2007-10-15', 'Kader'),
(11, 'Januar', '2006-01-21', 'Wakil Ketua'),
(12, 'Riska', '2004-05-17', 'Kader'),
(13, 'Fahmi', '2007-03-03', 'Kader'),
(14, 'Nova', '2005-08-12', 'Kader'),
(15, 'Ika', '1997-03-18', 'Pembina'),
(16, 'Agus', '2026-03-08', 'Dokter'),
(17, 'Ardiansyah', '2005-10-03', 'Kader');

-- --------------------------------------------------------

--
-- Struktur dari tabel `suplemen`
--

CREATE TABLE `suplemen` (
  `id_obat` int(11) NOT NULL,
  `nama_obat` varchar(50) NOT NULL,
  `kategori` char(20) NOT NULL,
  `jenis` char(20) NOT NULL,
  `jml_stok` int(11) NOT NULL,
  `id_petugas` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `suplemen`
--

INSERT INTO `suplemen` (`id_obat`, `nama_obat`, `kategori`, `jenis`, `jml_stok`, `id_petugas`) VALUES
(1, 'Sangobion', 'Tabet Tambah Darah', 'Tablet', 5, 2),
(2, 'Vitamin C', 'Vitamin', 'Tablet', 30, 2),
(3, 'Sangobion', 'Tabet Tambah Darah', 'Tablet', 79, 1),
(4, 'Vitamin D', 'Vitamin', 'Tablet', 50, 3),
(5, 'Vitamin A', 'Vitamin', 'Kapsul', 50, 4),
(6, 'kalsium', 'Mineral', 'Tablet', 80, 5),
(7, 'Ferrous Sulfate', 'Mineral', 'Sirup', 40, 6),
(8, 'Vitamin A', 'Vitamin', 'Tablet', 50, 8),
(9, 'Vitamin C', 'Vitamin', 'Tablet', 78, 9),
(10, 'Vitamin B', 'Vitamin', 'Kapsul', 50, 10),
(11, 'Sakatonik ABC', 'Vitamin', 'Tablet', 100, 11),
(12, 'Vitamin CIPI', 'Vitamin', 'Kapsul', 100, 12),
(13, 'Hufabion', 'Tabet Tambah Darah', 'Tablet', 50, 13),
(14, 'Maltofer', 'Tabet Tambah Darah', 'Tablet', 50, 14),
(15, 'Etabion', 'Tabet Tambah Darah', 'Tablet', 20, 15),
(16, 'Tonikum', 'Tabet Tambah Darah', 'Tablet', 50, 16),
(17, 'CDR', 'Mineral', 'Tablet', 100, 17),
(18, 'Enervon C', 'Mineral', 'Tablet', 60, 7);

-- --------------------------------------------------------

--
-- Struktur dari tabel `topik`
--

CREATE TABLE `topik` (
  `id_kegiatan` int(11) NOT NULL,
  `nama` varchar(50) NOT NULL,
  `deskripsi` varchar(200) NOT NULL,
  `kategori` char(20) NOT NULL,
  `sasaran` char(20) NOT NULL,
  `id_petugas` int(11) NOT NULL,
  `status` char(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `topik`
--

INSERT INTO `topik` (`id_kegiatan`, `nama`, `deskripsi`, `kategori`, `sasaran`, `id_petugas`, `status`) VALUES
(1, 'edukasi bahaya DBD', 'Edukasi remaja tentang bahaya DBD\ndan bagaimana mengatasinya', 'Penyuluhan', 'Ibu Hamil', 5, 'Biasa'),
(2, 'Penyuluhan Kesehatan Mental', 'Penyuluhan Kesehatan Menal bagi para Remaja', 'Penyuluhan', 'Remaja', 1, 'Penting'),
(3, 'Penyuluhan Seks Bebas', 'Pentingnya untuk tidak melakukan seks bebas', 'Penyuluhan', 'Remaja', 3, 'Penting'),
(4, 'Imunisasi', 'Imunisasi pada bayi', 'Imunisasi', 'Bayi', 4, 'Penting'),
(5, 'Kegiatan Imunisasi Balita', 'Pentingnya mekaukan imunisasi pada balita', 'Imunisasi', 'Balita', 5, 'Penting'),
(6, 'Penyuluhan Kesehatan', 'Penyuluhan kesehatan bagi bayi', 'Penyuluhan', 'Bayi', 6, 'Biasa'),
(7, 'Pengecekan Gizi', 'Pengecekan gizi bagi para anak remaja', 'Imunisasi', 'Remaja', 7, 'Biasa'),
(8, 'Sesi Edukasi dan Q&A', 'Sesi edukasi dan tanya jawab tentang kesehatan kepada dokter', 'Edukasi', 'Remaja', 8, 'Penting'),
(9, 'Edukasi Ibu Hamil', 'Edukasi kepada ibu hamil untuk mengurangi resiko berbagai macam penyakit', 'Edukasi', 'Ibu Hamil', 9, 'Penting'),
(10, 'Pengecekan Gizi Rutin Balita', 'Pengecekan gizi bagi para balita untuk mencegah berbagai macam penyakit', 'Imunisasi', 'Balita', 10, 'Penting'),
(11, 'Penyuluhan Bulanan', 'Penyuluhan kepada remaja ', 'Penyuluhan', 'Remaja', 11, 'Biasa'),
(12, 'Edukasi Untuk Bayi', 'Edukasi kepada para bayi agar terhindar dari berbagai macam penyakit', 'Edukasi', 'Bayi', 12, 'Biasa'),
(13, 'Imunisasi Rutin', 'Imunisasi rutin untuk para remaja', 'Imunisasi', 'Remaja', 13, 'Biasa'),
(14, 'Seminar Ibu Hamil', 'Seminar untuk para ibu hamil agar mengetahui apa yang akan dilakukan dan mengurangi resiko terjadinya kecacatan pada bayi nya', 'Penyuluhan', 'Ibu Hamil', 14, 'Penting'),
(15, 'Imunisasi Balita Rutin', 'Imunisasi balita rutin setiap bulan', 'Imunisasi', 'Balita', 15, 'Biasa'),
(16, 'Edukasi Keuangan', 'Meng Edukasi Keuangan', 'Edukasi', 'Remaja', 5, 'Penting'),
(17, 'Program Hamil', 'Program Kehamilan', 'Edukasi', 'Ibu Hamil', 16, 'Penting'),
(18, 'Imunisasi Balita', 'Menambhkan imun kepada balita', 'Imunisasi', 'Balita', 4, 'Biasa'),
(19, 'Edukasi Ibu Hamil', 'Edukasi', 'Edukasi', 'Ibu Hamil', 9, 'Penting'),
(20, 'Penyuluhan Remaja', 'Penyuluhan', 'Penyuluhan', 'Remaja', 17, 'Biasa'),
(21, 'Bahaya Judol', 'Jangan Terjerumus JUdol', 'Edukasi', 'Remaja', 1, 'Penting');

-- --------------------------------------------------------

--
-- Struktur dari tabel `trans_edukasi`
--

CREATE TABLE `trans_edukasi` (
  `id_kegiatan` int(11) NOT NULL,
  `keluhan` varchar(200) NOT NULL,
  `solusi` varchar(200) NOT NULL,
  `tgl_pemeriksaan` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `trans_edukasi`
--

INSERT INTO `trans_edukasi` (`id_kegiatan`, `keluhan`, `solusi`, `tgl_pemeriksaan`) VALUES
(7, 'Banyak Yg Kekurangan Gizi', 'Pemberian Gizi', '2026-07-08'),
(6, 'Tentang Kesehatan', 'Pemberian Suplemen', '2026-07-05'),
(8, 'Kurang Edukasi', 'Sosialisasi', '2026-07-07'),
(16, 'Tidak bisa mengatur keuangan', 'edukasi penggunaan keuangan', '2026-07-05'),
(5, 'sakit kepala', 'minum air hangat', '2026-05-19'),
(8, 'kurangnya pengetahuan umum', 'memberikan pengetahuan dan ilmu baru', '2026-08-23'),
(9, 'banyak yang sakit perut', 'minum air hangat', '2026-09-21'),
(10, 'terlalu kurus', 'minum banyak vitamin', '2026-11-22'),
(11, 'kurangnya pengetahuan', 'memberikan banyak pengetahuan', '2026-12-21'),
(12, 'banyak bayi yang sakit', 'memberikan obat vitamin', '2026-11-29'),
(13, 'banyak imun yang turun', 'memberikan vitamin dan obat mineral', '2026-01-04'),
(14, 'banyak ibu hamil yang belum mengeti banyak hal', 'memberikan edukasi terhadao ibu hamil sebanyak mungkin demi menjaga keselamatan para bayi', '2026-01-11'),
(15, 'banyak balita sakit', 'memberikan obat dan vitamin', '2026-04-12'),
(17, 'banyak yang kurang mengerti', 'memberikan lebih banyak pengetahuan', '2026-03-31'),
(18, 'banyak balita sakit', 'memberikan obat dan vitamin serta mineral', '2026-08-31'),
(19, 'kurangnya pengetahuan', 'memberikan ilmu baru', '2026-05-31');

-- --------------------------------------------------------

--
-- Struktur dari tabel `trans_fisik_gizi`
--

CREATE TABLE `trans_fisik_gizi` (
  `id_anggota` int(11) NOT NULL,
  `lingkar_lengan_atas` int(11) NOT NULL,
  `lingkar_kepala` int(11) NOT NULL,
  `tekanan_darah` int(11) NOT NULL,
  `hasil_imt` varchar(11) NOT NULL,
  `tgl_pemeriksaan` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `trans_fisik_gizi`
--

INSERT INTO `trans_fisik_gizi` (`id_anggota`, `lingkar_lengan_atas`, `lingkar_kepala`, `tekanan_darah`, `hasil_imt`, `tgl_pemeriksaan`) VALUES
(1, 15, 18, 90, '92.77%', '2026-07-07'),
(3, 13, 25, 89, '87.82%', '2026-07-07'),
(4, 20, 49, 80, '105.80%', '2026-07-07'),
(5, 55, 55, 70, '99.33%', '2026-07-08'),
(6, 75, 80, 70, '197.56%', '2026-07-08'),
(7, 10, 20, 150, '89.80%', '2026-07-08'),
(8, 20, 29, 100, '95.45%', '2026-07-08'),
(9, 70, 60, 120, '168.88%', '2026-07-09'),
(10, 22, 22, 100, '108.02%', '2026-07-09'),
(11, 50, 70, 100, '87.32%', '2026-07-09'),
(12, 30, 50, 90, '67.55%', '2026-07-09'),
(13, 70, 70, 100, '194.13%', '2026-07-09'),
(14, 40, 79, 88, '106.59%', '2026-07-10'),
(15, 40, 60, 100, '114.82%', '2026-07-10'),
(16, 70, 50, 100, '176.01%', '2026-07-10'),
(17, 40, 40, 60, '107.76%', '2026-07-10'),
(18, 40, 50, 100, '93.83%', '2026-07-10');

-- --------------------------------------------------------

--
-- Struktur dari tabel `trans_pemberian_suplemen`
--

CREATE TABLE `trans_pemberian_suplemen` (
  `id_anggota` int(11) NOT NULL,
  `id_obat` int(11) NOT NULL,
  `obat` int(11) NOT NULL,
  `sumber` char(20) NOT NULL,
  `keterangan` varchar(200) NOT NULL,
  `tgl_pemeriksaan` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `trans_pemberian_suplemen`
--

INSERT INTO `trans_pemberian_suplemen` (`id_anggota`, `id_obat`, `obat`, `sumber`, `keterangan`, `tgl_pemeriksaan`) VALUES
(1, 2, 20, 'Puskesmas', '2x sehari', '2026-07-08'),
(3, 1, 5, 'Puskesmas', '3x sehari', '2026-07-10'),
(4, 4, 10, 'Apotik', '3x sehari', '2026-07-10'),
(5, 5, 10, 'Mandiri', '2x sehari', '2026-07-10'),
(6, 6, 15, 'Puskesmas', '3x sehari', '2026-07-10'),
(7, 7, 10, 'Apotik', '2x sehari', '2026-07-10'),
(8, 8, 10, 'Puskesmas', '3x sehari', '2026-07-10'),
(9, 9, 20, 'Mandiri', '3x sehari', '2026-07-10'),
(10, 10, 15, 'Mandiri', '2x sehari', '2026-07-10'),
(11, 11, 10, 'Puskesmas', '2x sehari', '2026-07-10'),
(12, 12, 10, 'Apotik', '2x sehari', '2026-07-10'),
(13, 13, 5, 'Puskesmas', '2x sehari', '2026-07-10'),
(14, 14, 10, 'Puskesmas', '3x  sehari', '2026-07-10'),
(15, 15, 5, 'Apotik', '2x sehari', '2026-07-10'),
(16, 16, 5, 'Puskesmas', '2x sehari', '2026-07-10'),
(16, 16, 5, 'Puskesmas', '2x sehari', '2026-07-10'),
(17, 17, 20, 'Apotik', '3x sehari', '2026-07-10'),
(18, 9, 10, 'Puskesmas', '2x sehari', '2026-07-10'),
(1, 6, 12, 'Puskesmas', '3x sehari', '2026-07-10'),
(19, 3, 30, 'Puskesmas', '3x sehari', '2026-07-10'),
(20, 15, 20, 'Mandiri', '2x sehari', '2026-07-10'),
(16, 9, 12, 'Mandiri', '1x sehari', '2026-07-10'),
(7, 15, 10, 'Puskesmas', '2x sehari', '2026-07-10');

-- --------------------------------------------------------

--
-- Struktur dari tabel `user`
--

CREATE TABLE `user` (
  `id_petugas` int(11) NOT NULL,
  `nama` varchar(50) NOT NULL,
  `passowrd` varchar(20) NOT NULL,
  `foto_profil` varchar(255) NOT NULL DEFAULT 'user.jpg'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `user`
--

INSERT INTO `user` (`id_petugas`, `nama`, `passowrd`, `foto_profil`) VALUES
(1, 'admin', '123', 'user.jpg');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `anggota`
--
ALTER TABLE `anggota`
  ADD PRIMARY KEY (`id`);

--
-- Indeks untuk tabel `imt`
--
ALTER TABLE `imt`
  ADD KEY `id_anggota` (`id_anggota`);

--
-- Indeks untuk tabel `kegiatan`
--
ALTER TABLE `kegiatan`
  ADD KEY `id_kegiatan` (`id_kegiatan`);

--
-- Indeks untuk tabel `petugas`
--
ALTER TABLE `petugas`
  ADD PRIMARY KEY (`id_petugas`);

--
-- Indeks untuk tabel `suplemen`
--
ALTER TABLE `suplemen`
  ADD PRIMARY KEY (`id_obat`),
  ADD KEY `id_petugas` (`id_petugas`);

--
-- Indeks untuk tabel `topik`
--
ALTER TABLE `topik`
  ADD PRIMARY KEY (`id_kegiatan`),
  ADD KEY `id_petugas` (`id_petugas`);

--
-- Indeks untuk tabel `trans_edukasi`
--
ALTER TABLE `trans_edukasi`
  ADD KEY `id_kegiatan` (`id_kegiatan`);

--
-- Indeks untuk tabel `trans_fisik_gizi`
--
ALTER TABLE `trans_fisik_gizi`
  ADD KEY `id_anggota` (`id_anggota`);

--
-- Indeks untuk tabel `trans_pemberian_suplemen`
--
ALTER TABLE `trans_pemberian_suplemen`
  ADD KEY `id_obat` (`id_obat`),
  ADD KEY `id_anggota` (`id_anggota`);

--
-- Indeks untuk tabel `user`
--
ALTER TABLE `user`
  ADD KEY `id_petugas` (`id_petugas`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `anggota`
--
ALTER TABLE `anggota`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT untuk tabel `petugas`
--
ALTER TABLE `petugas`
  MODIFY `id_petugas` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT untuk tabel `suplemen`
--
ALTER TABLE `suplemen`
  MODIFY `id_obat` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;

--
-- AUTO_INCREMENT untuk tabel `topik`
--
ALTER TABLE `topik`
  MODIFY `id_kegiatan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `imt`
--
ALTER TABLE `imt`
  ADD CONSTRAINT `fk_imt_anggota` FOREIGN KEY (`id_anggota`) REFERENCES `anggota` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `kegiatan`
--
ALTER TABLE `kegiatan`
  ADD CONSTRAINT `kegiatan_ibfk_1` FOREIGN KEY (`id_kegiatan`) REFERENCES `topik` (`id_kegiatan`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `suplemen`
--
ALTER TABLE `suplemen`
  ADD CONSTRAINT `suplemen_ibfk_1` FOREIGN KEY (`id_petugas`) REFERENCES `petugas` (`id_petugas`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `topik`
--
ALTER TABLE `topik`
  ADD CONSTRAINT `topik_ibfk_1` FOREIGN KEY (`id_petugas`) REFERENCES `petugas` (`id_petugas`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `trans_edukasi`
--
ALTER TABLE `trans_edukasi`
  ADD CONSTRAINT `trans_edukasi_ibfk_1` FOREIGN KEY (`id_kegiatan`) REFERENCES `kegiatan` (`id_kegiatan`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `trans_fisik_gizi`
--
ALTER TABLE `trans_fisik_gizi`
  ADD CONSTRAINT `trans_fisik_gizi_ibfk_1` FOREIGN KEY (`id_anggota`) REFERENCES `imt` (`id_anggota`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `trans_pemberian_suplemen`
--
ALTER TABLE `trans_pemberian_suplemen`
  ADD CONSTRAINT `trans_pemberian_suplemen_ibfk_1` FOREIGN KEY (`id_obat`) REFERENCES `suplemen` (`id_obat`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `trans_pemberian_suplemen_ibfk_2` FOREIGN KEY (`id_anggota`) REFERENCES `anggota` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `user`
--
ALTER TABLE `user`
  ADD CONSTRAINT `user_ibfk_1` FOREIGN KEY (`id_petugas`) REFERENCES `petugas` (`id_petugas`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

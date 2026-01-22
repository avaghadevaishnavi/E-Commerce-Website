import { FaMale, FaFemale, FaChild } from "react-icons/fa";
import Navbar from "./Customer/Customersidepages/Navbar";
import { useNavigate } from "react-router-dom";


export default function Home() {
  const navigate=useNavigate();
  return (
    <>
     <Navbar/>

       <div style={{ backgroundColor: "#EFE9E3" }}>
        <div className="max-w-7xl mx-auto px-6 md:px-16 py-24 grid md:grid-cols-2 gap-14 items-center">
{/* LEFT CONTENT */}
<div className="text-center md:text-left">
  <h1 className="text-4xl sm:text-5xl md:text-6xl font-extrabold text-gray-900 mb-6 leading-tight">
    Style That Speaks <br />
    <span className="text-gray-700">Before You Do</span>
  </h1>

  <p className="text-base sm:text-lg text-gray-600 mb-8 max-w-lg mx-auto md:mx-0">
    Handpicked fashion collections for Men, Women & Kids.
    Designed to elevate your everyday look.
  </p>

  {/* <button className="px-10 py-4 bg-gray-900 text-white rounded-full font-semibold hover:bg-gray-800 transition">
    Explore Collection
  </button> */}

  {/* Added text under the button */}
  <p className="mt-4 text-sm text-gray-500 max-w-xs mx-auto md:mx-0">
    Discover exclusive pieces curated for every season and style.
  </p>
</div>



          {/* RIGHT IMAGE */}
          <div className="relative">
            <img
              src="https://png.pngtree.com/png-clipart/20240527/original/pngtree-men-s-clothing-and-accessory-collection-on-hanger-png-image_15181971.png"
              alt="fashion model"
              className="rounded-3xl shadow-xl w-full h-[300px] sm:h-[380px] md:h-[480px] object-cover"
            />
            <div className="absolute -bottom-4 -left-4 bg-white px-5 py-3 rounded-xl shadow-md">
              <p className="font-semibold text-gray-900">New Collection 2026</p>
              <p className="text-sm text-gray-500">Available Now</p>
            </div>
          </div>

        </div>
      </div>

      {/* ================= CATEGORY SECTION ================= */}
      <div style={{ backgroundColor: "#F9F8F6" }} className="px-6 md:px-10 py-20">
        <h2 className="text-3xl md:text-4xl font-bold text-center mb-14 text-gray-900">
          Shop By Category
        </h2>

        <div className="flex flex-col gap-12 max-w-7xl mx-auto">

          {/* MEN CARD */}
          <div
  className="flex flex-col md:flex-row items-center rounded-3xl shadow-md hover:shadow-xl transition-all px-0 md:px-12 py-0 gap-10"
  style={{ backgroundColor: "#EFE9E3" }}
>
  {/* IMAGE SECTION */}
  <div className="md:w-[40%] w-full flex justify-center items-center">
    <img
      src="https://freepngimg.com/thumb/model/27764-9-mens-fashion-transparent.png"
      alt="men fashion"
      className="h-[320px] md:h-[380px] object-contain"
    />
  </div>

  {/* CONTENT SECTION */}
  <div className="md:w-[60%] text-center md:text-left">
    <FaMale className="text-3xl text-gray-700 mb-3 mx-auto md:mx-0" />

    <h3 className="text-3xl font-bold text-gray-900 mb-4">
      Men's Fashion
    </h3>

    <p className="text-gray-600 text-lg leading-relaxed mb-6 max-w-xl">
      Discover the latest trends in casual, formal and ethnic wear
      designed for comfort and confidence.
    </p>

    <p className="text-xl font-semibold text-gray-800 mb-8">
      Flat 40% OFF on Men's Collection
    </p>

    <button className="px-10 py-4 bg-gray-900 text-white rounded-full font-semibold hover:bg-gray-800 transition" onClick={() => navigate("/men")}>
      Shop Men
    </button>
  </div>
</div>


          {/* WOMEN CARD */}
          <div
  className="flex flex-col md:flex-row items-center rounded-3xl shadow-md hover:shadow-xl transition-all px-0 md:px-12 py-1 gap-10"
  style={{ backgroundColor: "#EFE9E3" }}
>
  {/* IMAGE SECTION */}
  <div className="md:w-[40%] w-full flex justify-center items-center">
    <img
      src="https://www.pngmart.com/files/15/Asian-Women-Transparent-Background.png"
      alt="women fashion"
      className="h-[320px] md:h-[380px] object-contain"
    />
  </div>

  {/* CONTENT SECTION */}
  <div className="md:w-[60%] text-center md:text-left">
    <FaFemale className="text-3xl text-gray-700 mb-3 mx-auto md:mx-0" />

    <h3 className="text-3xl font-bold text-gray-900 mb-4">
      Women's Fashion
    </h3>

    <p className="text-gray-600 text-lg leading-relaxed mb-6 max-w-xl">
      Elegant styles, premium fabrics and modern designs for
      everyday wear and special occasions.
    </p>

    <p className="text-xl font-semibold text-gray-800 mb-8">
      Up to 50% OFF on Women's Collection
    </p>

    <button className="px-10 py-4 bg-gray-900 text-white rounded-full font-semibold hover:bg-gray-800 transition" onClick={() => navigate("/women")}>
      Shop Women
    </button>
  </div>
</div>


          {/* KIDS CARD */}
          <div
  className="flex flex-col md:flex-row items-center rounded-3xl shadow-md hover:shadow-xl transition-all px-0 md:px-12 py-0 gap-10"
  style={{ backgroundColor: "#EFE9E3" }}
>
  {/* IMAGE SECTION */}
  <div className="md:w-[40%] w-full flex justify-center items-center">
    <img
      src="https://imgs.search.brave.com/yKnQ3-1eoC_aQ1IIe4oLGpWLCc6PmlCoyGs5IgVeK3w/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly93d3cu/cG5nbWFydC5jb20v/ZmlsZXMvMjMvS2lk/cy1XZWFyLVBORy1U/cmFuc3BhcmVudC5w/bmc"
      alt="kids fashion"
      className="h-[300px] md:h-[360px] object-contain"
    />
  </div>

  {/* CONTENT SECTION */}
  <div className="md:w-[60%] text-center md:text-left">
    <FaChild className="text-3xl text-gray-700 mb-3 mx-auto md:mx-0" />

    <h3 className="text-3xl font-bold text-gray-900 mb-4">
      Kids' Fashion
    </h3>

    <p className="text-gray-600 text-lg leading-relaxed mb-6 max-w-xl">
      Comfortable, colorful and fun clothing designed to keep
      kids happy all day long.
    </p>

    <p className="text-xl font-semibold text-gray-800 mb-8">
      Buy 2 Get 1 Free on Kids Wear
    </p>

    <button className="px-10 py-4 bg-gray-900 text-white rounded-full font-semibold hover:bg-gray-800 transition" onClick={() => navigate("/kids")}>
      Shop Kids
    </button>
  </div>
</div>


        </div>
      </div>

      {/* ================= CTA SECTION ================= */}
      <div className=" text-black py-16 text-center px-6" style={{backgroundColor:"#D9CFC7"}}>
        <h2 className="text-3xl md:text-4xl font-bold mb-4">
          New Season, New Style
        </h2>
        <p className="mb-6 opacity-90">
          Flat 30% off on first purchase
        </p>
        <button className="px-10 py-4 bg-black text-white rounded-full font-semibold hover:scale-105 transition">
          Start Shopping
        </button>
      </div>
    </>
  );
}
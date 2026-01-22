import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { toast, ToastContainer } from "react-toastify";
import { getAllItems } from "../../../services/itemService";
import { saveOrderItem } from "../../../services/orderItemService";

export default function Men() {
  const [items, setItems] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    getAllItems()
      .then((res) => {
        setItems(res.data?.data || []);
      })
      .catch((err) => {
        console.error("Error fetching items", err);
        setItems([]);
      });
  }, []);

  return (
    <>
      <ToastContainer />

      <div className="px-6 md:px-10 py-10 bg-[#F9F8F6] min-h-screen">
        <h2 className="text-3xl font-bold mb-8 text-center">
          Men's Collection
        </h2>

        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-8">
          {items
            .filter((item) => item.section?.s_id === 1)
            .map((item) => (
              <div
                key={item.i_id}
                className="group bg-white rounded-2xl shadow-md hover:shadow-2xl transition"
              >
                <div className="overflow-hidden">
                  <img
                    src={item.i_image}  
                    alt={item.i_name}
                    className="h-64 w-full object-cover group-hover:scale-110 transition duration-500"
                  />
                </div>

                <div className="p-5">
                  <h3 className="font-semibold text-lg">
                    {item.i_name}
                  </h3>

                  <div className="flex justify-between items-center mt-3">
                    <span className="text-xl font-bold">
                      ₹{item.i_price}
                    </span>

                    <button
                      className="px-4 py-2 text-sm bg-black text-white rounded-full opacity-0 group-hover:opacity-100 transition"
                      onClick={() => {
                        let cart =
                          JSON.parse(localStorage.getItem("cart")) || [];

                        let existingItem = cart.find(
                          (i) => i.i_id === item.i_id
                        );

                        // 🔁 If already in cart
                        if (existingItem && existingItem.orderitem_id) {
                          existingItem.quantity += 1;
                          localStorage.setItem(
                            "cart",
                            JSON.stringify(cart)
                          );
                          toast.info("Quantity updated 🛒");
                          window.dispatchEvent(
                            new Event("cartUpdated")
                          );
                          return;
                        }

                        // 🆕 Save in DB
                        const orderItemPayload = {
                          o_quantity: 1,
                          o_price: item.i_price,
                          items: {
                            i_id: item.i_id
                          }
                        };

                        saveOrderItem(orderItemPayload)
                          .then((res) => {
                            const savedOrderItem = res.data.data;

                            cart.push({
                              ...item,
                              quantity: 1,
                              orderitem_id:
                                savedOrderItem.orderitem_id
                            });

                            localStorage.setItem(
                              "cart",
                              JSON.stringify(cart)
                            );
                            toast.success("Added to cart 🛒");
                            window.dispatchEvent(
                              new Event("cartUpdated")
                            );
                          })
                          .catch((err) => {
                            console.error(err);
                            toast.error("Failed to add item");
                          });
                      }}
                    >
                      Add To Cart
                    </button>
                  </div>
                </div>
              </div>
            ))}
        </div>
      </div>
    </>
  );
}
